package com.codingwithyazan.book_app.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector
import bookapp.composeapp.generated.resources.Res
import bookapp.composeapp.generated.resources.*
import org.jetbrains.compose.resources.StringResource

sealed class BottomNavigation(
    val route: String,
    val icon: ImageVector,
    val title: StringResource,

) {
    object HomeNavItem : BottomNavigation(
        route = "Home",
        icon = Icons.Filled.Home,
        title = Res.string.home
    )
    object AddBookNavItem : BottomNavigation(
        route = "AddBook",
        icon = Icons.Filled.Add,
        title = Res.string.add_book

    )
    object SettingsNavItem : BottomNavigation(
        route = "settings",
        icon = Icons.Filled.Settings,
        title = Res.string.settings
    )
}