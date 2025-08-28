package com.codingwithyazan.book_app.presentation.ui.add_book.add_book_viewmodel

import com.codingwithyazan.book_app.domain.core.ViewSingleAction

sealed class AddBookActions : ViewSingleAction {

    data object ReturnToHome : AddBookActions()
}