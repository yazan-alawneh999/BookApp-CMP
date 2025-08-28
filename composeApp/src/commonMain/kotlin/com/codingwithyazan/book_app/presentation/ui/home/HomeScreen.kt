package com.codingwithyazan.book_app.presentation.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.unit.dp
import bookapp.composeapp.generated.resources.Res
import bookapp.composeapp.generated.resources.book_library
import com.codingwithyazan.book_app.domain.core.ProgressBarState
import com.codingwithyazan.book_app.domain.core.UIComponent
import com.codingwithyazan.book_app.presentation.components.DefaultScreenUI
import com.codingwithyazan.book_app.presentation.ui.components.EmptyView
import com.codingwithyazan.book_app.presentation.ui.home.components.BookView
import com.codingwithyazan.book_app.presentation.ui.home.home_viewmodel.HomeEvents
import com.codingwithyazan.book_app.presentation.ui.home.home_viewmodel.HomeState
import kotlinx.coroutines.flow.Flow
import org.jetbrains.compose.resources.getString
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    state: HomeState,
    errors: Flow<UIComponent>,
    events: (HomeEvents) -> Unit,
    onAddBookClick : () -> Unit,
) {

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = stringResource(Res.string.book_library))
                },
                actions = {
                    IconButton(
                        modifier = Modifier.alpha(if (state.isFavourit) 1f else 0.3f),
                        onClick = {
                            events(HomeEvents.ToggelFavourit)
                        },
                    ) {
                        Icon(Icons.Default.Favorite, contentDescription = "Favorite")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    onAddBookClick()
                },
                content = {
                    Icon(Icons.Default.Add, contentDescription = "Add")
                }
            )
        }
    ) { paddingValues ->
        if ( state.books.isNullOrEmpty() ) {
            if (state.progressBarState == ProgressBarState.Idle) {
                EmptyView()
            }
        } else {
            DefaultScreenUI(
                modifier = Modifier.padding(paddingValues),
                errors = errors,
                progressBarState = state.progressBarState
            ) {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    items(state.books, key = { it.id }) {
                        BookView(book = it, onClick = {})
                    }

                }
            }
        }

    }

}