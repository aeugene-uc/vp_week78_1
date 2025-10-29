package com.assignment.week78_1.data.dto

data class WeatherResponse(
    val base: String,
    val clouds: Clouds,
    val rain: Rain?,
    val cod: Int,
    val coord: Coord,
    val dt: Long,
    val id: Int,
    val main: Main,
    val name: String,
    val sys: Sys,
    val timezone: Int,
    val visibility: Int,
    val weather: List<Weather>,
    val wind: Wind
)