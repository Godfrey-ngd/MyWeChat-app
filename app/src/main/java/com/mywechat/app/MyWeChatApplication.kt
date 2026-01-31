package com.mywechat.app

import android.app.Application
import com.mywechat.app.di.appModule
import com.mywechat.data.di.dataModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

/**
 * Application class for MyWeChat.
 * Initializes Koin dependency injection.
 */
class MyWeChatApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger(Level.DEBUG)
            androidContext(this@MyWeChatApplication)
            modules(
                appModule,
                dataModule
            )
        }
    }
}
