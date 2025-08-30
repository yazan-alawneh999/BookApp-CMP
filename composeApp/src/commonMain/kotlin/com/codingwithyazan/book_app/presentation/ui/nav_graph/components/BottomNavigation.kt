package com.codingwithyazan.book_app.presentation.ui.nav_graph.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.codingwithyazan.book_app.presentation.navigation.BottomNavigation
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun BottomNavigation(
    navController: NavHostController,
) {

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

//    Card(
//        modifier = Modifier
//            .fillMaxWidth(),
////            .padding(8.dp),
//        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
//        shape = RoundedCornerShape(0.dp)
//    ) {
        NavigationBar(
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.surface,
            tonalElevation = 8.dp,
        ) {
            val items = listOf(
                BottomNavigation.HomeNavItem,
                BottomNavigation.AddBookNavItem,
                BottomNavigation.SettingsNavItem,
            )

            items.forEach { item ->
                NavigationBarItem(
                    icon = {
                        Icon(
                            item.icon,
                            contentDescription = stringResource(item.title),
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.alpha(
                                alpha = if (currentRoute == item.route) 1f else 0.35f
                            )
                        )
                    },
                    label = { Text(stringResource(item.title)) },
                    selected = currentRoute == item.route,
                    onClick = {
//                        navController.navigate(item.route)
                        navController.navigate(item.route) {
                            popUpTo(navController.graph.startDestinationId) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                )
            }

        }

//    }
}