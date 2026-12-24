package com.mmdpuff.composemvvmlab

import android.app.Application
import com.mmdpuff.composemvvmlab.core.di.appModule
import com.mmdpuff.composemvvmlab.core.di.networkModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class MyApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger()
            androidContext(this@MyApplication)
            modules(appModule, networkModule)
        }
    }
}
