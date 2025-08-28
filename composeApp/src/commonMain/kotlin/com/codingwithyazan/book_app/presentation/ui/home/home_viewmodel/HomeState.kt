package com.codingwithyazan.book_app.presentation.ui.home.home_viewmodel

import com.codingwithyazan.book_app.domain.core.ProgressBarState
import com.codingwithyazan.book_app.domain.core.ViewState
import com.codingwithyazan.book_app.domain.database.entities.BookEntity

data class HomeState(
    val progressBarState: ProgressBarState = ProgressBarState.Idle,
    val isFavourit: Boolean = false,
    val books: List<BookEntity>? = emptyList(),
) : ViewState
