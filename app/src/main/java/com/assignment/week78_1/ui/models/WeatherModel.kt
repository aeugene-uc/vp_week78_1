package com.assignment.week78_1.ui.models

import java.time.LocalDateTime
import java.time.ZonedDateTime

data class WeatherModel(
    val city: String,
    val weather: String,
    val description: String,
    val temp: Double,
    val humidity: Int,
    val wind: Double,
    val feelsLike: Double,
    val rainFall: Double? = 0.0,
    val pressure: Int,
    val clouds: Int,
    val icon: String,

    val sunrise: ZonedDateTime,
    val sunset: ZonedDateTime,
    val date: LocalDateTime
)