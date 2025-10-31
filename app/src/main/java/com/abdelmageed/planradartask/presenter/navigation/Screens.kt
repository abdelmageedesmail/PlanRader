package com.abdelmageed.planradartask.presenter.navigation

enum class Screens {
    CITIES,
    CITY_WEATHER_DETAILS;
}

sealed class NavGraphItem(val route: String) {
    data object Cities : NavGraphItem(Screens.CITIES.name)
    data object CityWeatherDetails : NavGraphItem(Screens.CITY_WEATHER_DETAILS.name)
}