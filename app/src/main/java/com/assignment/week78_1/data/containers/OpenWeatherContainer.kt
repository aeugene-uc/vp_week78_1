package com.assignment.week78_1.data.containers

import com.assignment.week78_1.data.interceptors.OpenWeatherInterceptor
import com.assignment.week78_1.data.repositories.OpenWeatherRepository
import com.assignment.week78_1.data.services.OpenWeatherService
import com.google.gson.GsonBuilder
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class OpenWeatherContainer {
    companion object {
        val BASE_URL = "https://api.openweathermap.org/data/2.5/"
        val API_KEY = "fc93f1cebabde7fb1dd7fb899a9b0886"
    }

    private val client = OkHttpClient
        .Builder()
        .addInterceptor(OpenWeatherInterceptor(API_KEY))
        .build()

    private val retrofit = Retrofit
        .Builder()
        .addConverterFactory(GsonConverterFactory.create(GsonBuilder().create()))
        .baseUrl(BASE_URL)
        .client(client)
        .build()

    private val retrofitService: OpenWeatherService by lazy {
        retrofit.create(OpenWeatherService::class.java)
    }

    val repository: OpenWeatherRepository by lazy {
        OpenWeatherRepository(retrofitService)
    }
}