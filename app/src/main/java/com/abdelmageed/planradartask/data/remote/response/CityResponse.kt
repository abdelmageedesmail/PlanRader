package com.abdelmageed.planradartask.data.remote.response

import com.abdelmageed.planradartask.domain.model.City
import kotlinx.serialization.Serializable

@Serializable
data class CityResponse(
    val base: String? = null,
    val clouds: Clouds? = null,
    val cod: Int? = null,
    val coord: Coord? = null,
    val dt: Int? = null,
    val id: Int? = null,
    val main: Main? = null,
    val name: String? = null,
    val sys: Sys? = null,
    val timezone: Int? = null,
    val visibility: Int? = null,
    val weather: List<Weather?>? = null,
    val wind: Wind? = null
)

@Serializable
data class Clouds(
    val all: Int? = null
)

@Serializable
data class Coord(
    val lat: Double? = null,
    val lon: Double? = null
)

@Serializable
data class Main(
    val feels_like: Double? = null,
    val grnd_level: Double? = null,
    val humidity: Double? = null,
    val pressure: Double? = null,
    val sea_level: Double? = null,
    val temp: Double? = null,
    val temp_max: Double? = null,
    val temp_min: Double? = null
)

@Serializable
data class Sys(
    val country: String? = null,
    val id: Int? = null,
    val sunrise: Int? = null,
    val sunset: Int? = null,
    val type: Int? = null
)

@Serializable
data class Weather(
    val description: String? = null,
    val icon: String? = null,
    val id: Int? = null,
    val main: String? = null
)

@Serializable
data class Wind(
    val deg: Int? = null,
    val speed: Double? = null
)

fun CityResponse.toCityModel() = City(
    name = name,
    lat = coord?.lat,
    lon = coord?.lon,
    weatherStatus = weather?.getOrNull(0)?.main,
    description = weather?.getOrNull(0)?.description,
    icon = weather?.getOrNull(0)?.icon,
    temp = main?.temp,
    humidity = main?.humidity,
    windSpeed = wind?.speed

)