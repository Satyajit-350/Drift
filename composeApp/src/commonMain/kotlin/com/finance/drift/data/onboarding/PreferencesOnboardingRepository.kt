package com.finance.drift.data.onboarding

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import com.finance.drift.domain.onboarding.*
import kotlinx.coroutines.flow.map

/**
 * preferences onboarding impl to save the data
 */
class PreferencesOnboardingRepository(private val store: DataStore<Preferences>) : OnboardingRepository {
    //getting the saved data from pref and will check on onboarding
    override val completedSetup = store.data.map { prefs ->
        if (prefs[Completed] != true) null else OnboardingSetup(
            dailyLimitMinor = prefs[Limit] ?: 100_000,
            currencyCode = prefs[Currency] ?: "INR",
            alertAtEightyPercent = prefs[Alert] ?: true,
            dailySummary = prefs[Daily] ?: true,
            weeklyReport = prefs[Weekly] ?: false,
        )
    }

    //saving the data after onboarding step complete
    override suspend fun complete(setup: OnboardingSetup) {
        store.edit { prefs ->
            prefs[Limit] = setup.dailyLimitMinor
            prefs[Currency] = setup.currencyCode
            prefs[Alert] = setup.alertAtEightyPercent
            prefs[Daily] = setup.dailySummary
            prefs[Weekly] = setup.weeklyReport
            prefs[Completed] = true
        }
    }

    private companion object {
        val Completed = booleanPreferencesKey("onboarding_completed")
        val Limit = longPreferencesKey("daily_limit_minor")
        val Currency = stringPreferencesKey("currency")
        val Alert = booleanPreferencesKey("alert_eighty_percent")
        val Daily = booleanPreferencesKey("daily_summary")
        val Weekly = booleanPreferencesKey("weekly_report")
    }
}
