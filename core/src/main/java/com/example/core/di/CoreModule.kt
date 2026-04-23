package com.example.core.di

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.serialization.json.Json
import org.koin.dsl.module

val coreModule = module {

    single {
        Json {
            isLenient = true
            ignoreUnknownKeys = true
            prettyPrint = true
            explicitNulls = false
            encodeDefaults = true
        }
    }

    single { CoroutineScope(SupervisorJob() + Dispatchers.IO) }
}