package com.codingwithyazan.book_app.domain.model

data class SetBookFaviourtParams(
    val bookId: Int,
    val isFavourite: Boolean,
) {
}