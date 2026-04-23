package com.example.network.utils

sealed class NetworkError(
    message: String? = null,
    cause: Throwable? = null,
) : Exception(message, cause)

data class ApiError(
    val code: Int,
    override val message: String? = null,
    override val cause: Throwable? = null,
) : NetworkError(message = message, cause = cause)

data class ServerError(
    val code: Int,
    override val message: String? = null,
    override val cause: Throwable? = null,
) : NetworkError(message = message, cause = cause)

data class NoInternetError(
    override val message: String? = "No internet connection",
    override val cause: Throwable? = null,
) : NetworkError(message = message, cause = cause)

data class UnknownError(
    override val message: String? = null,
    override val cause: Throwable? = null,
) : NetworkError(message = message, cause = cause)

data class TooManyRequests(
    override val message: String? = "TooManyRequests",
    override val cause: Throwable? = null,
) : NetworkError(message = "TooManyRequests", cause = cause)