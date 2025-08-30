package com.codingwithyazan.book_app

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.*
import androidx.navigation.compose.rememberNavController
import com.codingwithyazan.book_app.domain.busniess.enums.DarkModeOption
import com.codingwithyazan.book_app.presentation.theme.AppTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

import com.codingwithyazan.book_app.presentation.ui.nav_graph.SetNavGraph
import com.codingwithyazan.book_app.presentation.ui.nav_graph.SharedViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
@Preview
fun App() {
    val sharedViewModel = koinViewModel<SharedViewModel>()
    val darkMode by sharedViewModel.darkModeOption.collectAsState()
    val isDarkMode =
        when (darkMode) {
            DarkModeOption.LIGHT -> false
            DarkModeOption.DARK -> true
            DarkModeOption.SYSTEM_DEFAULT -> isSystemInDarkTheme()
        }


    AppTheme(
        isDarkMode,
    ) {
        SetNavGraph(
            navController = rememberNavController(),
            sharedViewModel = sharedViewModel,
        )
    }
}