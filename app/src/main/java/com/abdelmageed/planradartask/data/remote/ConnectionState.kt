package com.abdelmageed.planradartask.data.remote

sealed class ConnectionState {
    data object Available : ConnectionState()
    data object Unavailable : ConnectionState()
}