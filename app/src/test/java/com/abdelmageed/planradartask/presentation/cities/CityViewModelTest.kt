package com.abdelmageed.planradartask.presentation.cities

import app.cash.turbine.test
import com.abdelmageed.planradartask.data.remote.BaseResult
import com.abdelmageed.planradartask.data.remote.ErrorStatus
import com.abdelmageed.planradartask.domain.model.City
import com.abdelmageed.planradartask.domain.usecase.AddCityUseCase
import com.abdelmageed.planradartask.presenter.cities.CityEvent
import com.abdelmageed.planradartask.presenter.cities.CityState
import com.abdelmageed.planradartask.presenter.cities.CityViewModel
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.Assert.*

class CityViewModelTest {

    private lateinit var viewModel: CityViewModel
    private lateinit var addCityUseCase: AddCityUseCase
    private val testDispatcher = StandardTestDispatcher()

    @OptIn(ExperimentalCoroutinesApi::class)
    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        addCityUseCase = mockk()
        viewModel = CityViewModel(addCityUseCase)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `searchOnCity should update state with loading and then success`() = runTest {
        val cityName = "London"
        val expectedCity = City(
            name = "London",
            lat = 51.5074,
            lon = -0.1278,
            weatherStatus = "Clear",
            description = "clear sky",
            icon = "01d",
            temp = 20.0,
            humidity = 60.0,
            windSpeed = 5.0
        )

        coEvery { addCityUseCase.invoke(cityName) } returns flowOf(
            BaseResult.Success(expectedCity)
        )

        viewModel.cityState.test {
            assertEquals(CityState(), awaitItem())

            viewModel.searchOnCity(cityName)

            val loadingState = awaitItem()
            assertTrue(loadingState.isLoading)
            assertNull(loadingState.data)

            val successState = awaitItem()
            assertFalse(successState.isLoading)
            assertEquals(expectedCity, successState.data)
        }
    }


    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun `searchOnCity should emit error event on failure`() = runTest {

        val cityName = "AnyErrorCity"
        coEvery { addCityUseCase.invoke(cityName) } returns flowOf(
            BaseResult.Error(ErrorStatus.NOT_FOUND)
        )

        viewModel.searchOnCity(cityName)
        advanceUntilIdle()

        viewModel.events.test {
            val event = awaitItem()
            assertTrue(event is CityEvent.Error)
            assertEquals(ErrorStatus.NOT_FOUND, (event as CityEvent.Error).status)
        }
    }
}