package com.codingwithyazan.book_app.domain.repository

import com.codingwithyazan.book_app.domain.busniess.enums.DarkModeOption
import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    fun getDarkMode(): Flow<DarkModeOption>
        suspend fun setDarkMode(mode: DarkModeOption)
}