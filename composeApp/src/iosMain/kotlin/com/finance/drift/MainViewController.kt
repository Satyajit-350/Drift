package com.finance.drift

import androidx.compose.ui.window.ComposeUIViewController
import com.finance.drift.core.di.initKoin
import com.finance.drift.data.preferences.PREFERENCES_FILE_NAME
import kotlinx.cinterop.ExperimentalForeignApi
import platform.Foundation.*

@OptIn(ExperimentalForeignApi::class)
private val koinApplication by lazy {
    val directory = NSFileManager.defaultManager.URLForDirectory(
        NSApplicationSupportDirectory, NSUserDomainMask, null, true, null
    ) ?: error("Application support directory unavailable")
    initKoin(requireNotNull(directory.path) + "/" + PREFERENCES_FILE_NAME)
}

fun MainViewController(): platform.UIKit.UIViewController {
    koinApplication // Initialize once, even if the host recreates its view controller.
    return ComposeUIViewController { App() }
}
