package com.example.agm.kiosk

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("agm-registration-booth", "engine ready=$ok ($message)") }
    }
}
