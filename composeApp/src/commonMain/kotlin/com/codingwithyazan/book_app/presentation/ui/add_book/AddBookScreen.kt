package com.codingwithyazan.book_app.presentation.ui.add_book

import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import bookapp.composeapp.generated.resources.Res
import bookapp.composeapp.generated.resources.*
import com.codingwithyazan.book_app.domain.core.ProgressBarState
import com.codingwithyazan.book_app.domain.core.UIComponent
import com.codingwithyazan.book_app.presentation.components.DefaultScreenUI
import com.codingwithyazan.book_app.presentation.ui.add_book.add_book_viewmodel.AddBookEvents
import com.codingwithyazan.book_app.presentation.ui.add_book.add_book_viewmodel.AddBookState
import com.codingwithyazan.book_app.presentation.ui.components.FieldEditText
import kotlinx.coroutines.flow.Flow
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddBookScreen(
    state: AddBookState,
    events: (AddBookEvents) -> Unit,
    errors: Flow<UIComponent>,
//    onPopBackStack: () -> Unit,


    ) {

    Scaffold(

        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(Res.string.add_book)
                    )
                },
                actions = {
                    IconButton(onClick = { events(AddBookEvents.AddBook) }) {
                        if (state.progressBarState == ProgressBarState.ButtonLoading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(24.dp)
                                ,
                                color = MaterialTheme.colorScheme.primary,
                                strokeWidth = 2.dp
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = stringResource(Res.string.add_book)
                            )
                        }

                    }
                }
            )

        }
    ) {
        DefaultScreenUI(
            modifier = Modifier.padding(top = it.calculateTopPadding()),
            errors = errors,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)

                    .verticalScroll(state = rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                FieldEditText(
                    value = state.image,
                    onValueChange = { events(AddBookEvents.ChangeBookImage(it)) },
                    label = stringResource(Res.string.book_image),
                    errorText =  state.imageError  ,
                    isError = state.isImageError
                )
                FieldEditText(
                    value = state.title,
                    onValueChange = { events(AddBookEvents.ChangeBookTitle(it)) },
                    label = stringResource(Res.string.book_name),
                    errorText = state.titleError,
                    isError = state.isTitleError
                )
                FieldEditText(
                    value = state.author,
                    onValueChange = { events(AddBookEvents.ChangeBookAuthor(it)) },
                    label = stringResource(Res.string.book_author),
                    errorText = state.authorError,
                    isError = state.isAuthorError
                )
                FieldEditText(
                    value = state.summary,
                    onValueChange = { events(AddBookEvents.ChangeBookSummary(it)) },
                    label = stringResource(Res.string.book_summary),
                    errorText = state.summaryError,
                    isError = state.isSummaryError
                )
                FieldEditText(
                    value = state.category,
                    onValueChange = { events(AddBookEvents.ChangeBookCategory(it)) },
                    label = stringResource(Res.string.book_category),
                    errorText = state.categoryError,
                    isError = state.isCategoryError
                )
                FieldEditText(
                    value = state.tags,
                    onValueChange = { events(AddBookEvents.ChangeBookTags(it)) },
                    label = stringResource(Res.string.book_tags),
                    errorText = state.tagsError,
                    isError = state.isTagsError
                )


            }

        }
    }


}