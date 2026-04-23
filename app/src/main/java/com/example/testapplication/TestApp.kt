package com.example.testapplication

import android.app.Application
import androidx.appcompat.app.AppCompatDelegate
import com.example.core.di.coreModule
import com.example.network.di.networkModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class TestApp : Application()  {

    override fun onCreate() {
        super.onCreate()
        initKoin()
        setTheme()
    }

    private fun initKoin() {
        startKoin {
            androidLogger()
            androidContext(applicationContext)

            modules(
                coreModule,
                networkModule,
            )
        }
    }

    private fun setTheme() {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)
    }
}