package com.finance.drift.data.preferences

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import okio.Path.Companion.toPath

const val PREFERENCES_FILE_NAME = "drift.preferences_pb"

/** Called only by the Koin singleton definition, never by a screen. */
fun createPreferencesStore(filePath: String): DataStore<Preferences> =
    PreferenceDataStoreFactory.createWithPath(produceFile = { filePath.toPath() })
