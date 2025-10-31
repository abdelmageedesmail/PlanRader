package com.abdelmageed.planradartask.extension

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun Date.toFormattedDateTime(): String {
    val formatter = SimpleDateFormat("dd.MM.yyyy - HH:mm", Locale.ENGLISH)
    return formatter.format(this)
}