package com.abdelmageed.planradartask.presenter.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.abdelmageed.planradartask.presenter.cities.CitiesScreenUi
import com.abdelmageed.planradartask.presenter.shared.SharedViewModel
import com.abdelmageed.planradartask.presenter.weatherDetails.WeatherDetailsScreenUi


@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    innerPadding: PaddingValues,
    startDest: String = Screens.CITIES.name,
    sharedViewModel: SharedViewModel = hiltViewModel()
) {
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = startDest
    ) {
        composable(NavGraphItem.Cities.route) {
            CitiesScreenUi(navController, sharedViewModel)
        }
        composable(NavGraphItem.CityWeatherDetails.route) {
            WeatherDetailsScreenUi(navController, sharedViewModel, innerPadding)
        }
    }
}
