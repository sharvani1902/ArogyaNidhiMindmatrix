package com.arogyanidhi

import android.app.Application
import com.arogyanidhi.data.AppContainer

class ArogyaNidhiApp : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
