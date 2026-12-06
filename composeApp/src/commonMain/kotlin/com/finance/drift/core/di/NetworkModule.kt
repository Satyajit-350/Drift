package com.finance.drift.core.di

import com.finance.drift.core.network.createDriftSupabaseClient
import com.finance.drift.core.security.SecureSessionManager
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.SessionManager
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.postgrest
import org.koin.dsl.module

/**
 * Created by Satyajit on 05/12/26
 **/
val networkModule = module {
    single<SessionManager> { SecureSessionManager(get()) }
    single { createDriftSupabaseClient(get()) }
    single { get<SupabaseClient>().auth }
    single { get<SupabaseClient>().postgrest }
}