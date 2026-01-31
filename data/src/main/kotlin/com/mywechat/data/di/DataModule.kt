package com.mywechat.data.di

import com.mywechat.data.network.ApiClient
import com.mywechat.data.network.AuthInterceptor
import com.mywechat.data.local.TokenStorage
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

/**
 * Koin module for data layer dependencies.
 */
val dataModule = module {
    // Token storage (DataStore-based)
    single { TokenStorage(androidContext()) }

    // Auth interceptor for adding tokens to requests
    single { AuthInterceptor(get()) }

    // API client (Retrofit + OkHttp)
    single { ApiClient(get()) }
}
