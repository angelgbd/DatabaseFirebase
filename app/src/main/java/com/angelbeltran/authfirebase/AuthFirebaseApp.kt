package com.angelbeltran.authfirebase

import android.app.Application
import android.content.Context

class AuthFirebaseApp : Application() {
    companion object {
        lateinit var context: Context
    }

    override fun onCreate() {
        super.onCreate()
        context = this
    }
}
