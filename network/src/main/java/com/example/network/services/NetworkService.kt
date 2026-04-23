package com.example.network.services

import com.example.network.models.WorkoutResponseBody
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.Path
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.http.appendPathSegments

class NetworkService(
    private val client: HttpClient,
) {

    suspend fun getWorkout(
        id: Int,
    ): WorkoutResponseBody {
        return client.get {
            url {
                appendPathSegments("interval-timers", id.toString())
            }
        }.body()
    }

}