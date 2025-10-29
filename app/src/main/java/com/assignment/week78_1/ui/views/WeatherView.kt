package com.assignment.week78_1.ui.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.capitalize
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.assignment.week78_1.data.dto.Weather
import com.assignment.week78_1.ui.viewmodels.AppViewModel
import java.time.format.DateTimeFormatter
import com.assignment.week78_1.R
import com.assignment.week78_1.ui.components.StatCard
import kotlin.math.round

@Composable
fun WeatherView(
    viewModel: AppViewModel
) {
    val weatherState = viewModel.currentWeather.collectAsState()

    val weather = weatherState.value!!
    val hourFormatter = DateTimeFormatter.ofPattern("HH:mm")

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Row(
                modifier = Modifier.padding(vertical = 2.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    tint = Color.White,
                    contentDescription = null
                )
                Text(
                    text = "Kota ${weather.city}",
                    color = Color.White,
                    fontSize = 14.sp
                )
            }
        }

        item {
            Text(
                fontSize = 32.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                text = "${weather.date.month.toString().lowercase().capitalize()} ${weather.date.dayOfMonth}"
            )
        }

        item {
            Text(
                fontSize = 12.sp,
                color = Color.Gray,
                text = "Updated as of ${weather.date.format(hourFormatter)}"
            )
        }

        item {
            Row(
                modifier = Modifier.padding(vertical = 60.dp)
            ) {
                Column(
                    modifier = Modifier.weight(0.5f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    AsyncImage(
                        model = "https://openweathermap.org/img/wn/${weather.icon}@2x.png",
                        contentDescription = null,
                        modifier = Modifier.size(64.dp)
                    )
                    Text(
                        text = weather.weather,
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = "${round(weather.temp).toInt()}°C",
                        color = Color.White,
                        fontSize = 48.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .weight(0.5f),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(
                            when (weather.weather) {
                                "Rain" -> R.drawable.panda_rain
                                "Clouds" -> R.drawable.panda_cloudy
                                "Clear" -> R.drawable.panda_sunny
                                else -> R.drawable.panda_rain
                            }
                        ),
                        contentDescription = null,
                        modifier = Modifier.size(130.dp)
                    )
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                StatCard(
                    imageId = R.drawable.icon_humidity,
                    label = "Humidity",
                    content = "${weather.humidity}%"
                )
                StatCard(
                    imageId = R.drawable.icon_wind,
                    label = "Wind",
                    content = "${weather.wind}km/h"
                )
                StatCard(
                    imageId = R.drawable.icon_feels_like,
                    label = "Feels Like",
                    content = "${weather.feelsLike}°C"
                )
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                StatCard(
                    imageId = R.drawable.vector_2,
                    label = "Rain Fall",
                    content = "${weather.rainFall ?: 0.0} mm"
                )
                StatCard(
                    imageId = R.drawable.devices,
                    label = "Pressure",
                    content = "${weather.pressure}hPa"
                )
                StatCard(
                    imageId = R.drawable.cloud,
                    label = "Clouds",
                    content = "${weather.clouds}%"
                )
            }
        }

        item {
            Spacer(modifier = Modifier.height(18.dp))
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painter = painterResource(R.drawable.vector),
                        modifier = Modifier.size(24.dp),
                        contentDescription = null
                    )
                    Text(
                        "SUNRISE",
                        color = Color(0xffb7b8be),
                        fontSize = 10.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = weather.sunrise.format(hourFormatter).uppercase(),
                        fontSize = 14.sp
                    )
                }

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painter = painterResource(R.drawable.vector_21png),
                        modifier = Modifier.size(24.dp),
                        contentDescription = null
                    )
                    Text(
                        "SUNSET",
                        color = Color(0xffb7b8be),
                        fontSize = 10.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = weather.sunset.format(hourFormatter).uppercase(),
                        fontSize = 14.sp
                    )
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(18.dp))
        }
    }
}