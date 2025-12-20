package com.luna.rest_test.application

import android.app.Application
import org.koin.core.context.startKoin
import com.luna.rest_test.di.appModule
import org.koin.android.ext.koin.androidContext

class CoinApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@CoinApp)
            modules(appModule)
        }
    }
}

