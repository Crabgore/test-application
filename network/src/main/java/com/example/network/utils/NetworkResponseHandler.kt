package com.example.network.utils

import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.RedirectResponseException
import io.ktor.client.plugins.ServerResponseException
import io.ktor.client.request.HttpRequest
import io.ktor.http.HttpStatusCode
import kotlinx.io.IOException

internal class NetworkResponseHandler {

    suspend fun handleResponseError(cause: Throwable, request: HttpRequest) {
        throw when (cause) {
            is IOException -> NoInternetError(cause = cause)
            is ClientRequestException -> {
                when (val status = cause.response.status) {
                    HttpStatusCode.TooManyRequests -> TooManyRequests(cause = cause)
                    else -> ApiError(code = status.value, cause = cause)
                }
            }
            is ServerResponseException -> {
                ServerError(code = cause.response.status.value, cause = cause)
            }
            is RedirectResponseException ->{
                ApiError(code = cause.response.status.value, cause = cause)
            }
            else -> {
                UnknownError(message = cause.message, cause = cause)
            }
        }
    }
}


