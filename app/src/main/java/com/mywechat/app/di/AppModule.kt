package com.mywechat.app.di

import com.mywechat.app.BuildConfig
import com.mywechat.data.local.AppDatabase
import com.mywechat.data.network.ApiClient
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

/**
 * Koin module for app-level dependencies.
 */
val appModule = module {
    // Room database
    single { AppDatabase.getInstance(androidContext()) }

    // DAOs
    single { get<AppDatabase>().conversationDao() }
    single { get<AppDatabase>().messageDao() }

    // Configure ApiClient with BuildConfig URLs
    single {
        ApiClient(
            authInterceptor = get(),
            baseUrl = BuildConfig.GATEWAY_URL
        )
    }
}
