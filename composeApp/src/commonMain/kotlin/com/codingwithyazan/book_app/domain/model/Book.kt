package com.codingwithyazan.book_app.domain.model

import com.codingwithyazan.book_app.domain.database.entities.BookEntity

data class Book(
    val image: String,
    val title: String,
    val summary: String,
    val isFavorite: Boolean,
    val category: String,
    val tags: List<String>,
    val author: String,
    ) {
    fun toBookEntity(): BookEntity {
        return BookEntity(
            image = image,
            title = title,
            summary = summary,
            isFavorite = isFavorite,
            category = category,
            tags = tags,
            author = author
        )
    }


}
