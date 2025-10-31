package com.abdelmageed.planradartask.data.remote

import kotlinx.serialization.Serializable


@Serializable
data class ErrorsResponse(
    val errors: Errors?
)

@Serializable
data class Errors(
    val statusCode: String?,
    val message: String?
) {
    override fun toString(): String {
        return message ?: "Bad Request"
    }
}

enum class ErrorStatus(var message: String, val code: Int) {
    SERVER_ERROR("Internal Server Error , we will repair it", 500),
    UNAUTHORIZED("Unauthorized User please confirm your email or password", 401),
    REQUEST_ERROR("Error in request", 400),
    UNKNOWN_ERROR("Unknown error, we will repair it", 0),
    FORBIDDEN("Forbidden, please confirm your email or password", 403),
    NOT_FOUND("Not Found", 404),
    GENERAL_ERROR("Error Occurred", 1), ;

    companion object {
        fun getStatusValue(code: Int): ErrorStatus {
            return entries.find { it.code == code } ?: UNKNOWN_ERROR
        }
    }
}