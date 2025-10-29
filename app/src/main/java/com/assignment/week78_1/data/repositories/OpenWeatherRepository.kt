package com.assignment.week78_1.data.repositories

import com.assignment.week78_1.data.services.OpenWeatherService
import com.assignment.week78_1.ui.models.WeatherModel
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.ZoneOffset
import java.time.ZonedDateTime
import kotlin.math.round

class OpenWeatherRepository(private val service: OpenWeatherService) {
    suspend fun getWeatherByCity(city: String): WeatherModel? {
        val response = service.getWeatherByCity(city)

        if (!response.isSuccessful) {
            return null
        }

        val weather = response.body()!!

        return WeatherModel(
            city = weather.name,
            weather = weather.weather.get(0).main,
            description = weather.weather.get(0).description,
            temp = weather.main.temp,
            humidity = weather.main.humidity,
            wind = weather.wind.speed,
            feelsLike = weather.main.feels_like,
            rainFall = weather.rain?.oneHour,
            pressure = weather.main.pressure,
            clouds = weather.clouds.all,
            icon = weather.weather.get(0).icon,

            sunrise = ZonedDateTime.ofInstant(
                Instant.ofEpochSecond(weather.sys.sunrise),
                ZoneOffset.ofTotalSeconds(weather.timezone)
            ),
            sunset = ZonedDateTime.ofInstant(
                Instant.ofEpochSecond(weather.sys.sunset),
                ZoneOffset.ofTotalSeconds(weather.timezone)
            ),
            date = LocalDateTime.ofInstant(
                Instant.ofEpochSecond(weather.dt),
                ZoneId.systemDefault()
            )
        )
    }
}