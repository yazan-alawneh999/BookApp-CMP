package com.codingwithyazan.book_app.presentation.ui.nav_graph

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import bookapp.composeapp.generated.resources.Res
import bookapp.composeapp.generated.resources.add_book
import bookapp.composeapp.generated.resources.book_library
import bookapp.composeapp.generated.resources.settings
import com.codingwithyazan.book_app.presentation.navigation.AddBook
import com.codingwithyazan.book_app.presentation.navigation.BottomNavigation
import com.codingwithyazan.book_app.presentation.navigation.Home
import com.codingwithyazan.book_app.presentation.ui.add_book.AddBookScreen
import com.codingwithyazan.book_app.presentation.ui.add_book.add_book_viewmodel.AddBookActions
import com.codingwithyazan.book_app.presentation.ui.add_book.add_book_viewmodel.AddBookEvents
import com.codingwithyazan.book_app.presentation.ui.add_book.add_book_viewmodel.AddBookViewModel
import com.codingwithyazan.book_app.presentation.ui.home.HomeScreen
import com.codingwithyazan.book_app.presentation.ui.home.home_viewmodel.HomeEvents
import com.codingwithyazan.book_app.presentation.ui.home.home_viewmodel.HomeViewModel
import com.codingwithyazan.book_app.presentation.ui.nav_graph.components.BottomNavigation
import com.codingwithyazan.book_app.presentation.ui.settings.SettingsScreen
import kotlinx.coroutines.flow.onEach
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SetNavGraph(
    navController: NavHostController,
    sharedViewModel: SharedViewModel,
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val sharedState by sharedViewModel.uiState.collectAsStateWithLifecycle()
    Scaffold(

        bottomBar = {
            BottomNavigation(navController = navController)
        },
        floatingActionButton = {
            if (currentRoute == BottomNavigation.HomeNavItem.route) {
//                Log.d("SetNavGraph", "currentRoute: $currentRoute")
                FloatingActionButton(
                    onClick = {
//                        navController.navigate(BottomNavigation.AddBookNavItem.route)
                        navController.navigate(BottomNavigation.AddBookNavItem.route) {
                            popUpTo(navController.graph.startDestinationId) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }

                    },
                    content = {
                        Icon(Icons.Default.Add, contentDescription = "Add")
                    }
                )
            }
        }
    ) {


        NavHost(
            modifier = Modifier.fillMaxSize()
                .padding(bottom = it.calculateBottomPadding()),
            navController = navController,
            startDestination = BottomNavigation.HomeNavItem.route,


            ) {
            composable(BottomNavigation.HomeNavItem.route) {
                val homeViewModel = koinViewModel<HomeViewModel>()
                val homeState by homeViewModel.uiState.collectAsStateWithLifecycle()
                HomeScreen(
                    state = homeState,
                    events = homeViewModel::onTriggerEvent,
                    errors = homeViewModel.errors,
                    onAddBookClick = {
                        navController.navigate(AddBook)
                    }
                )
            }
            composable(BottomNavigation.AddBookNavItem.route) {
                val addBookViewModel = koinViewModel<AddBookViewModel>()
                val addBookState by addBookViewModel.uiState.collectAsStateWithLifecycle()

                LaunchedEffect(addBookViewModel) {
                    addBookViewModel.action.onEach { action ->
                        when (action) {
                            is AddBookActions.ReturnToHome -> {
                                navController.popBackStack()
                            }
                        }
                    }.collect {}
                }

                AddBookScreen(
                    state = addBookState,
                    events = addBookViewModel::onTriggerEvent,
                    errors = addBookViewModel.errors,

                )
            }

            composable(BottomNavigation.SettingsNavItem.route) {
                SettingsScreen(
                  state = sharedState,
                    events = sharedViewModel::onTriggerEvent,
                    errors = sharedViewModel.errors,

                )
            }
        }
    }


}