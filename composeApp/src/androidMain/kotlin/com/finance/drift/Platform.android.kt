package com.finance.drift

import android.os.Build

class AndroidPlatform : Platform {
    override val name: String = "Android ${Build.VERSION.SDK_INT}"
    override val type: String = "android"
    override val osVersion: String = Build.VERSION.RELEASE
}

actual fun getPlatform(): Platform = AndroidPlatform()