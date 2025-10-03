package com.seucom.minierp

import android.app.Application
import com.seucom.minierp.core.di.networkModule
import com.seucom.minierp.core.di.repositoryModule
import com.seucom.minierp.di.useCaseModule
import com.seucom.minierp.di.viewModelModule
import com.seucom.minierp.di.hilangBarangModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class MyApplication: Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger(Level.NONE)
            androidContext(this@MyApplication)
            modules(
                listOf(
                    networkModule,
                    repositoryModule,
                    useCaseModule,
                    viewModelModule,
                    hilangBarangModule
                )
            )
        }
    }
}