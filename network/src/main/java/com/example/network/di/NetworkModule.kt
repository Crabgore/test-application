package com.example.network.di

import com.example.network.HttpClientFactory
import com.example.network.services.NetworkService
import com.example.network.usecases.GetWorkoutUseCase
import com.example.network.usecases.GetWorkoutUseCaseImpl
import com.example.network.utils.NetworkResponseHandler
import io.ktor.client.HttpClient
import kotlinx.serialization.json.Json
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val networkModule = module {
    singleOf(::HttpClientFactory)
    singleOf(::NetworkResponseHandler)

    single {
        Json {
            ignoreUnknownKeys = true
            isLenient = true
        }
    }

    single<HttpClient> {
        get<HttpClientFactory>().createHttpClient(
            networkResponseHandler = get()
        )
    }

    single {
        NetworkService(
            client = get()
        )
    }

    factoryOf(::GetWorkoutUseCaseImpl) bind GetWorkoutUseCase::class
}