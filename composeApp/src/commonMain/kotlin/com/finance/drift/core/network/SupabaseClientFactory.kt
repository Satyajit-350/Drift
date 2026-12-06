package com.finance.drift.core.network

import com.finance.drift.BuildKonfig
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.auth.FlowType
import io.github.jan.supabase.auth.SessionManager
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.serializer.KotlinXSerializer
import kotlinx.serialization.json.Json
import kotlin.time.Duration.Companion.seconds

/**
 * Created by Satyajit on 06/12/26
 **/
fun createDriftSupabaseClient(sessionManager: SessionManager): SupabaseClient =
    createSupabaseClient(
        supabaseUrl = BuildKonfig.SUPABASE_URL,
        supabaseKey = BuildKonfig.SUPABASE_KEY,
    ){
        defaultSerializer = KotlinXSerializer(Json { ignoreUnknownKeys = true; explicitNulls = false })
        requestTimeout = 20.seconds

        install(Auth){
            this.sessionManager = sessionManager
            alwaysAutoRefresh = true
            autoLoadFromStorage = true
            flowType = FlowType.PKCE
            scheme = "drift"
            host = "auth-callback"
        }
        install(Postgrest)
    }