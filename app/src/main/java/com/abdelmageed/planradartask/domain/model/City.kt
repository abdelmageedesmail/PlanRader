package com.abdelmageed.planradartask.domain.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class City(
    val name: String? = null,
    val lat: Double? = null,
    val lon: Double? = null,
    val weatherStatus: String? = null,
    val description: String? = null,
    val icon: String? = null,
    val temp: Double? = null,
    val humidity: Double? = null,
   val windSpeed: Double?=null
) : Parcelable