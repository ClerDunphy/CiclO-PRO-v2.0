package com.clara.ciclo.data.remote

import javax.inject.Inject
import javax.inject.Singleton

/**
 * Provides and configures the Supabase client instance.
 * Singleton to ensure a single client across the app.
 */
@Singleton
class SupabaseClientProvider @Inject constructor() {

    companion object {
        // TODO: Move these to BuildConfig or a secure config source
        private const val SUPABASE_URL = "https://your-project.supabase.co"
        private const val SUPABASE_ANON_KEY = "your-anon-key"
    }

    // TODO: Initialize and return SupabaseClient
    // val client: SupabaseClient by lazy {
    //     createSupabaseClient(
    //         supabaseUrl = SUPABASE_URL,
    //         supabaseKey = SUPABASE_ANON_KEY
    //     ) {
    //         install(Auth)
    //         install(Postgrest)
    //         install(Realtime)
    //     }
    // }
}
