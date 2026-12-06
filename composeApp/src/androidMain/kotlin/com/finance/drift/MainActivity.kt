package com.finance.drift

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.handleDeeplinks
import org.koin.android.ext.android.inject

class MainActivity : ComponentActivity() {
    private val supabase: SupabaseClient by inject()

    override fun onCreate(savedInstanceState: Bundle?) {
        // installSplashScreen() is called unconditionally.
        // On API 24-30 the compat library renders drawable/splash_icon.xml.
        // On API 31+ the OS uses drawable-v31/splash_icon.xml natively;
        // installSplashScreen() just handles the postSplashScreenTheme transition.
        installSplashScreen()

        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        // Opened from a Supabase email link: exchange it for a session; the root gate then shows Main.
        supabase.handleDeeplinks(intent)

        setContent {
            App()
        }
    }

    // singleTask: a link tapped while the app is running arrives here instead of a new activity.
    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        supabase.handleDeeplinks(intent)
    }
}
