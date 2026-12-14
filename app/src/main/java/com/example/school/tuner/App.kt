package com.example.school.tuner

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("pickup-threshold-test", "engine ready=$ok ($message)") }
    }
}
