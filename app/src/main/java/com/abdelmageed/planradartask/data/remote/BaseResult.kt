package com.abdelmageed.planradartask.data.remote

import kotlinx.serialization.Serializable


sealed class BaseResult<out T : Any, out U : Any> {
    data class Success<T : Any>(val data: T) : BaseResult<T, Nothing>()
    data class Error<U : Any>(val error: U) : BaseResult<Nothing, U>()
}

@Serializable
data class ApiResponse<T>(
    val statusCode: String,
    val message: String = "",
    val devMessage: String? = null,
    val shouldLogOut: Boolean = false,
    val data: T? = null
)