package com.codingwithyazan.book_app.domain.repository

import com.codingwithyazan.book_app.domain.model.Book
import com.codingwithyazan.book_app.domain.database.entities.BookEntity
import kotlinx.coroutines.flow.Flow

interface BookRepository {
    suspend fun addBook(book: Book)

    suspend fun updateBook(book: Book)

    suspend fun deleteBook(bookId: Int)

    suspend fun getBookById(bookId: Int) : BookEntity

    fun getBookByIdFlow(bookId: Int) : Flow<BookEntity?>


    fun readAllBooks() : Flow<List<BookEntity>>
    fun readAllBooksSortedByFavorite() : Flow<List<BookEntity>>

    suspend  fun setFavoriteBook(isFavorite: Boolean, id: Int)

}