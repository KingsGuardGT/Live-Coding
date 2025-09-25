package com.seucom.minierp.di

import com.seucom.minierp.core.domain.usecase.MiniERPUseCase
import com.seucom.minierp.core.domain.usecase.MiniERPUseCaseImpl
import org.koin.dsl.module

val useCaseModule = module {
    factory<MiniERPUseCase> { MiniERPUseCaseImpl(get()) }
}