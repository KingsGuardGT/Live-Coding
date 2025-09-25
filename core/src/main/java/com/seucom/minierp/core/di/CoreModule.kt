package com.seucom.minierp.core.di

import com.seucom.minierp.core.data.source.MiniERPRepositoryImpl
import com.seucom.minierp.core.data.source.remote.RemoteDataSource
import com.seucom.minierp.core.data.source.remote.network.ApiService
import com.seucom.minierp.core.domain.repository.MiniERPRepository
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

val networkModule = module {
    single {
        OkHttpClient.Builder()
            .addInterceptor(HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY))
            .connectTimeout(180, TimeUnit.SECONDS)
            .readTimeout(180, TimeUnit.SECONDS)
            .build()
    }
    single {
        val retrofit = Retrofit.Builder()
            .baseUrl("https://minierp-api.seucom.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .client(get())
            .build()
        retrofit.create(ApiService::class.java)
    }
}

val repositoryModule = module {
    single { RemoteDataSource(get()) }
    single<MiniERPRepository> { MiniERPRepositoryImpl(get()) }
}