package com.seucom.minierp.di

import com.seucom.minierp.core.domain.usecase.MiniERPUseCase
import com.seucom.minierp.core.domain.usecase.MiniERPUseCaseImpl
import com.seucom.minierp.ui.screen.login.LoginViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val useCaseModule = module {
    factory<MiniERPUseCase> { MiniERPUseCaseImpl(get()) }
}

val viewModelModule = module {
    viewModel { LoginViewModel(get()) }
}