package com.abdelmageed.planradartask.presenter.shared

import androidx.lifecycle.ViewModel
import com.abdelmageed.planradartask.domain.model.City
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class SharedViewModel @Inject constructor() : ViewModel() {

    private val _selectedCity = MutableStateFlow<City?>(null)
    val selectedCity: StateFlow<City?> get() = _selectedCity

    fun selectCity(city: City) {
        _selectedCity.value = city
    }

    fun clearSelection() {
        _selectedCity.value = null
    }
}