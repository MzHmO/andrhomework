package com.example.homework

import android.app.Application
import com.example.homework.di.appModule
import com.example.homework.di.profileModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class HomeworkApp : Application() {
    override fun onCreate() {
        super.onCreate()
        
        startKoin {
            androidContext(this@HomeworkApp)
            modules(appModule, profileModule)
        }
    }
}
