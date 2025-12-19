package com.luna.rest_test.di

import org.koin.dsl.module
import okhttp3.logging.HttpLoggingInterceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.luna.rest_test.network.CoinApi

val appModule = module {
    single {
        val logger = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        OkHttpClient.Builder()
            .addInterceptor(logger)
            .build()

    }
    
    single {
        Retrofit.Builder()
            .baseUrl("https://api.coinpaprika.com/")
            .client(get())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    single<CoinApi> {
        get<Retrofit>().create(CoinApi::class.java)
    }
} 
