package com.codingwithyazan.book_app.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.codingwithyazan.book_app.domain.busniess.enums.DarkModeOption
import com.codingwithyazan.book_app.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class SettingsRepositoryImpl(
    private val dataStore: DataStore<Preferences>
) : SettingsRepository
{
    companion object {
        private val DARK_MODE_KEY = stringPreferencesKey("dark_mode")
    }

    override fun getDarkMode(): Flow<DarkModeOption> =
        dataStore.data.map { preferences ->
            when (preferences[DARK_MODE_KEY]) {
                DarkModeOption.DARK.name -> DarkModeOption.DARK
                DarkModeOption.LIGHT.name -> DarkModeOption.LIGHT
                else -> DarkModeOption.SYSTEM_DEFAULT
            }
        }


    override suspend fun setDarkMode(mode: DarkModeOption) {
       dataStore.edit { preferences ->
           preferences[DARK_MODE_KEY] = mode.name
       }
    }
}

