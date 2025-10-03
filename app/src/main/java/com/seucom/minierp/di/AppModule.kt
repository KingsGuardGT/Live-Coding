package com.seucom.minierp.di

import com.seucom.minierp.core.domain.usecase.MiniERPUseCase
import com.seucom.minierp.core.domain.usecase.MiniERPUseCaseImpl
import com.seucom.minierp.ui.screen.login.LoginViewModel
import com.seucom.minierp.ui.screen.hilangBarang.HilangBarangListViewModel
import com.seucom.minierp.ui.screen.hilangBarang.HilangBarangCreateViewModel
import com.seucom.minierp.ui.screen.hilangBarang.HilangBarangDetailViewModel
import com.seucom.minierp.core.domain.repository.MiniERPRepository
import com.seucom.minierp.core.data.source.MiniERPRepositoryImpl
import com.seucom.minierp.core.data.source.remote.RemoteDataSource
import com.seucom.minierp.core.data.source.remote.network.ApiService
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

private const val BASE_API_URL = "https://minierp-api.seucom.com/"

val useCaseModule = module {
    factory<MiniERPUseCase> { MiniERPUseCaseImpl(get()) }
}

val viewModelModule = module {
    viewModel { LoginViewModel(get()) }
}

val hilangBarangModule = module {
    single {
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_API_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        retrofit.create(ApiService::class.java)
    }
    single { RemoteDataSource(get()) }
    single<MiniERPRepository> { MiniERPRepositoryImpl(get()) }
    viewModel { HilangBarangListViewModel(get()) }
    viewModel { HilangBarangCreateViewModel(get()) }
    viewModel { HilangBarangDetailViewModel(get()) }
}
