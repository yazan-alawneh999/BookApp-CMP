package com.codingwithyazan.book_app.data.local.repository

import com.codingwithyazan.book_app.data.local.database.BookDatabase
import com.codingwithyazan.book_app.domain.model.Book
import com.codingwithyazan.book_app.domain.database.entities.BookEntity
import com.codingwithyazan.book_app.domain.repository.BookRepository
import kotlinx.coroutines.flow.Flow

class BookRepositoryImpl(private val database: BookDatabase) : BookRepository {
    private val bookDao = database.bookDao()

    override suspend fun addBook(book: Book) = bookDao.insertBook(book.toBookEntity())


   override  suspend fun updateBook(book: Book) = bookDao.updateBook(book.toBookEntity())


   override  suspend fun deleteBook(bookId: Int) = bookDao.deleteBookById(bookId)


   override  suspend fun getBookById(bookId: Int) : BookEntity = bookDao.getBookById(bookId)


   override  fun getBookByIdFlow(bookId: Int) : Flow<BookEntity?> = bookDao.getBookByIdFlow(bookId)


   override fun readAllBooks() : Flow<List<BookEntity>> = bookDao.readAllBooks()

   override fun readAllBooksSortedByFavorite() : Flow<List<BookEntity>> = bookDao.readAllBooksSortedByFavoriteFlow()


   override   suspend  fun setFavoriteBook(isFavorite: Boolean, id: Int) = bookDao.setFavoriteBook(isFavorite, id)


}