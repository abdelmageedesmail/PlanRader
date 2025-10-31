package com.abdelmageed.planradartask.presentation.shared

import app.cash.turbine.test
import com.abdelmageed.planradartask.domain.model.City
import com.abdelmageed.planradartask.presenter.shared.SharedViewModel
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.junit.jupiter.api.assertNull
import org.junit.Assert.*

class SharedViewModelTest {
    private lateinit var viewModel: SharedViewModel

    @Before
    fun setup() {
        viewModel = SharedViewModel()
    }

    @Test
    fun `selectCity should update selectedCity state`() = runTest {
        val city = City(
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

        viewModel.selectedCity.test {
            assertNull(awaitItem())

            viewModel.selectCity(city)
            assertEquals(city, awaitItem())
        }
    }

    @Test
    fun `clearSelection should reset selectedCity to null`() = runTest {
        val city = City(name = "London")
        viewModel.selectCity(city)

        viewModel.selectedCity.test {
            assertEquals(city, awaitItem())

            viewModel.clearSelection()
            assertNull(awaitItem())
        }
    }
}