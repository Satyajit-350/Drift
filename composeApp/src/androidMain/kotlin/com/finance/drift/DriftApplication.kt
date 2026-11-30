package com.finance.drift

import android.app.Application
import com.finance.drift.core.di.initKoin
import com.finance.drift.data.preferences.PREFERENCES_FILE_NAME

class DriftApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin(filesDir.resolve(PREFERENCES_FILE_NAME).absolutePath)
    }
}
