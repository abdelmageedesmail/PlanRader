package com.abdelmageed.planradartask.presenter.cities

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.abdelmageed.planradartask.data.remote.BaseResult
import com.abdelmageed.planradartask.data.remote.ErrorStatus
import com.abdelmageed.planradartask.domain.model.City
import com.abdelmageed.planradartask.domain.usecase.AddCityUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CityState(
    val data: City? = null,
    val isLoading: Boolean = false
)

sealed class CityEvent {
    data class Error(val status: ErrorStatus) : CityEvent()
}


@HiltViewModel
class CityViewModel @Inject constructor(
    private val addCityUseCase: AddCityUseCase
) : ViewModel() {

    private val _cityState = MutableStateFlow(CityState())
    val cityState: StateFlow<CityState> get() = _cityState

    private val _events = Channel<CityEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    fun searchOnCity(name: String) {
        viewModelScope.launch {
            _cityState.value = _cityState.value.copy(data = null, isLoading = true)
            addCityUseCase.invoke(cityName = name).catch {
                _cityState.value = _cityState.value.copy(
                    data = null,
                    isLoading = false
                )
                _events.send(CityEvent.Error(ErrorStatus.GENERAL_ERROR))
            }.collect {
                when (it) {
                    is BaseResult.Success -> _cityState.value = _cityState.value.copy(
                        data = it.data,
                        isLoading = false
                    )

                    is BaseResult.Error -> {
                        _cityState.value = _cityState.value.copy(
                            data = null,
                            isLoading = false
                        )
                        _events.send(CityEvent.Error(it.error))
                    }
                }
            }
        }
    }
}