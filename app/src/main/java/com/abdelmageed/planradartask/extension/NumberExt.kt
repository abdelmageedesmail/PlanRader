package com.abdelmageed.planradartask.extension

import java.util.Locale


fun Double.toCelsiusFromKelvin(): String {
    val celsius = this - 273.15
    return String.format(Locale.ENGLISH, "%.1f°C", celsius)
}