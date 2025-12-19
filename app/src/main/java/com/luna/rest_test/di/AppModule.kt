package com.luna.rest_test.di

import com.luna.rest_test.data.api.CoinApi
import com.luna.rest_test.data.api.repository.RemoteSourceImpl
import com.luna.rest_test.data.repository.CoinRepositoryImpl
import com.luna.rest_test.data.repository.RemoteSource
import com.luna.rest_test.domain.repository.CoinRepository
import com.luna.rest_test.domain.use_case.GetCoinsUseCase
import com.luna.rest_test.presentation.screens.coin_list.CoinListViewModel
import org.koin.dsl.module
import okhttp3.logging.HttpLoggingInterceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import org.koin.core.module.dsl.viewModel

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

    single<RemoteSource> {
        RemoteSourceImpl(get())
    }

    single<CoinRepository> {
        CoinRepositoryImpl(get())
    }

    factory {
        GetCoinsUseCase(get())
    }

    viewModel {
        CoinListViewModel(get())
    }
} 
