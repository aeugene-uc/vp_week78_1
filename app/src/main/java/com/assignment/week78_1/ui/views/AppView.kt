package com.assignment.week78_1.ui.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.assignment.week78_1.ui.viewmodels.AppViewModel
import com.assignment.week78_1.R
import com.assignment.week78_1.ui.components.SearchBar
import com.assignment.week78_1.ui.viewmodels.Views
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

@Composable
fun AppView() {
    var viewModel: AppViewModel = viewModel()
    var currentView = viewModel.currentView.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Image(
            painter = painterResource(R.drawable.weather_home_2),
            modifier = Modifier.fillMaxSize(),
            contentDescription = null
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 22.dp)
        ) {
            SearchBar(
                onSearch = {query ->
                    viewModel.search(query)
                }
            )

            when (currentView.value) {
                Views.SEARCH -> SearchView()
                Views.NOT_FOUND -> NotFoundView()
                Views.WEATHER -> WeatherView(viewModel)
            }
        }
    }
}