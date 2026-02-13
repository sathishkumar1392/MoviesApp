package com.sathish.moviesapp

import android.app.Application
import com.sathish.moviesapp.di.dataModule
import com.sathish.moviesapp.di.networkModule
import com.sathish.moviesapp.di.viewModel
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class MovieApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        configureDI()
    }

    private fun configureDI() {
        startKoin {
            androidContext(this@MovieApplication)
            androidLogger(level = Level.DEBUG)
            modules(networkModule, dataModule, viewModel)
        }
    }
}