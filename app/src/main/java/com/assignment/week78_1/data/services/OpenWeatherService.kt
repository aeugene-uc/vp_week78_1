package com.assignment.week78_1.data.services

import com.assignment.week78_1.data.dto.WeatherResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface OpenWeatherService {
    @GET("weather")
    suspend fun getWeatherByCity(
        @Query("q") city: String
    ): Response<WeatherResponse>
}