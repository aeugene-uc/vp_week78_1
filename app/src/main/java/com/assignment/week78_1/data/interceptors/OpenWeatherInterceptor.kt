package com.assignment.week78_1.data.interceptors

import okhttp3.Interceptor
import okhttp3.Response

class OpenWeatherInterceptor(private val apiKey: String) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val original = chain.request()
        val originalUrl = original.url

        val newUrl = originalUrl.newBuilder()
            .addQueryParameter("appid", apiKey)
            .addQueryParameter("units", "metric")
            .build()

        val newRequest = original.newBuilder()
            .url(newUrl)
            .build()

        return chain.proceed(newRequest)
    }
}