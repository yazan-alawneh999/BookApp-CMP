package com.codingwithyazan.book_app.data.local.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import okio.Path.Companion.toPath



expect class PlatformContext

expect fun provideDataStoreFile(context: PlatformContext): String

fun createDataStore(
    context: PlatformContext
): DataStore<Preferences> =
    PreferenceDataStoreFactory.createWithPath(
        produceFile = { provideDataStoreFile(
            context
        ).toPath() }
    )

internal const val dataStoreFileName = "user_preferences.preferences_pb"