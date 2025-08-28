package com.codingwithyazan.book_app.presentation.ui.add_book.add_book_viewmodel

import com.codingwithyazan.book_app.domain.core.ViewEvent

sealed  class AddBookEvents: ViewEvent{
    data class ChangeBookTitle(val title: String): AddBookEvents()
    data class ChangeBookAuthor(val author: String): AddBookEvents()
    data class ChangeBookSummary(val description: String): AddBookEvents()
    data class ChangeBookImage(val image: String): AddBookEvents()

    data class ChangeBookCategory(val category: String): AddBookEvents()
    data class ChangeBookTags(val tags: String): AddBookEvents()
    data class ChangeBookFavorite(val isFavorite: Boolean): AddBookEvents()
    data class ChangeBookIsFavorite(val isFavorite: Boolean): AddBookEvents()

    object AddBook: AddBookEvents()

}