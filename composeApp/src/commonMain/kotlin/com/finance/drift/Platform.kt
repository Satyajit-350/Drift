package com.finance.drift

interface Platform {
    /** Display name with version, e.g. "Android 34" or "iOS 18.2". */
    val name: String
    /** Stable lowercase id sent to the backend: "android" or "ios". */
    val type: String
    val osVersion: String
}

expect fun getPlatform(): Platform