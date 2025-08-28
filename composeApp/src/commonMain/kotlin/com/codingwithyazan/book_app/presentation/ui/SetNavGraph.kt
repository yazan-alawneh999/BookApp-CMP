package com.codingwithyazan.book_app.presentation.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.codingwithyazan.book_app.presentation.navigation.AddBook
import com.codingwithyazan.book_app.presentation.navigation.Home
import com.codingwithyazan.book_app.presentation.ui.add_book.AddBookScreen
import com.codingwithyazan.book_app.presentation.ui.add_book.add_book_viewmodel.AddBookActions
import com.codingwithyazan.book_app.presentation.ui.add_book.add_book_viewmodel.AddBookViewModel
import com.codingwithyazan.book_app.presentation.ui.home.HomeScreen
import com.codingwithyazan.book_app.presentation.ui.home.home_viewmodel.HomeViewModel
import kotlinx.coroutines.flow.onEach
import org.koin.compose.koinInject

@Composable
fun SetNavGraph(
    navController: NavHostController,
) {
    val homeViewModel = koinInject<HomeViewModel>()

    val addBookViewModel = koinInject<AddBookViewModel>()

    LaunchedEffect(addBookViewModel) {
        addBookViewModel
            .action
            .onEach { action ->
            when (action) {
                is AddBookActions.ReturnToHome -> {
                    navController.popBackStack()
                }
            }
        }.collect{}
    }

    NavHost(
        navController = navController,
        startDestination = Home,
    ) {
        composable<Home>(){
            val state by homeViewModel.uiState.collectAsStateWithLifecycle()
            HomeScreen(
                state = state,
                events = homeViewModel::onTriggerEvent,
                errors = homeViewModel.errors,
                onAddBookClick = {
                    navController.navigate(AddBook)
                }
            )
        }
        composable<AddBook>(){
            val state by addBookViewModel.uiState.collectAsStateWithLifecycle()
            AddBookScreen(
                state = state,
                events = addBookViewModel::onTriggerEvent,
                errors = addBookViewModel.errors,
            )
        }
    }
}