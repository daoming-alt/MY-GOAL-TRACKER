package com.goaltracker.android

import android.app.Application
import com.goaltracker.android.di.appModule
import com.goaltracker.android.di.dataModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import timber.log.Timber

class GoalTrackerApp : Application() {
    override fun onCreate() {
        super.onCreate()

        if (BuildConfig.DEBUG)
            Timber.plant(Timber.DebugTree())


        startKoin {
            androidContext(this@GoalTrackerApp)
            androidLogger()


            modules(
                appModule,
                dataModule,
            )
        }
    }
}