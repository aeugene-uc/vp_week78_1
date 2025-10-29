package com.assignment.week78_1.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.assignment.week78_1.data.containers.OpenWeatherContainer
import com.assignment.week78_1.ui.models.WeatherModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

enum class Views {
    SEARCH,
    WEATHER,
    NOT_FOUND
}

class AppViewModel : ViewModel() {
    private val repository = OpenWeatherContainer().repository

    private val _currentWeather = MutableStateFlow<WeatherModel?>(null)
    val currentWeather: StateFlow<WeatherModel?> = _currentWeather

    private val _currentView = MutableStateFlow<Views>(Views.SEARCH)
    val currentView: StateFlow<Views> = _currentView

    fun setCurrentView(view: Views) {
        _currentView.value = view
    }

    fun search(city: String) {
        viewModelScope.launch {
            try {
                val weather = repository.getWeatherByCity(city)

                if (weather == null) {
                    setCurrentView(Views.NOT_FOUND)
                } else {
                    _currentWeather.value = weather
                    setCurrentView(Views.WEATHER)
                }
            } catch (e: Exception) {
                e.printStackTrace()
                setCurrentView(Views.NOT_FOUND)
            }
        }
    }
}
