package com.example.network

import com.example.network.utils.NetworkResponseHandler
import com.example.utils.Constants.BASE_URL
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.HttpCallValidator
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.request.header
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

internal class HttpClientFactory(
    private val json: Json,
) {

    fun createHttpClient(
        networkResponseHandler: NetworkResponseHandler,
    ): HttpClient {
        return HttpClient(OkHttp) {
            expectSuccess = true

            install(ContentNegotiation) {
                json(json)
            }

            install(HttpTimeout) {
                connectTimeoutMillis = 30000
                requestTimeoutMillis = 30000
                socketTimeoutMillis = 30000
            }

            defaultRequest {
                url(BASE_URL)
                header(HttpHeaders.ContentType, ContentType.Application.Json)
                header("App-Token", "test-app-token")
            }

            install(HttpCallValidator) {
                handleResponseExceptionWithRequest(networkResponseHandler::handleResponseError)
            }
        }
    }

}