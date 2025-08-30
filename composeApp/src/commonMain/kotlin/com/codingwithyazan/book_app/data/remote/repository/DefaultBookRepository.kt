package com.codingwithyazan.book_app.data.remote.repository

import androidx.sqlite.SQLiteException
import com.codingwithyazan.book_app.data.local.database.dao.FavoriteBookDao
import com.codingwithyazan.book_app.data.mappers.toBook
import com.codingwithyazan.book_app.data.mappers.toBookEntity
import com.codingwithyazan.book_app.data.remote.network.RemoteBookDataSource
import com.codingwithyazan.book_app.domain.core.DataError
import com.codingwithyazan.book_app.domain.core.EmptyResult
import com.codingwithyazan.book_app.domain.model.RemoteBook
import com.codingwithyazan.book_app.domain.repository.BookRepository
import com.codingwithyazan.book_app.domain.repository.RemoteBookRepository
import kotlinx.coroutines.flow.Flow
import  com.codingwithyazan.book_app.domain.core.Result
import com.codingwithyazan.book_app.domain.core.map
import kotlinx.coroutines.flow.map

class DefaultBookRepository(
    private val remoteBookDataSource: RemoteBookDataSource,
    private val favoriteBookDao: FavoriteBookDao,
) : RemoteBookRepository {

    override suspend fun searchBooks(query: String): Result<List<RemoteBook>, DataError.Remote> {
        return remoteBookDataSource
            .searchBooks(query)
            .map { dto ->
                dto.results.map { it.toBook() }
            }
    }

    override suspend fun getBookDescription(bookId: String): com.codingwithyazan.book_app.domain.core.Result<String?, DataError> {
        val localResult = favoriteBookDao.getFavoriteBook(bookId)

        return if (localResult == null) {
            remoteBookDataSource
                .getBookDetails(bookId)
                .map { it.description }
        } else {
            Result.Success(localResult.description)
        }
    }

    override fun getFavoriteBooks(): Flow<List<RemoteBook>> {
        return favoriteBookDao
            .getFavoriteBooks()
            .map { bookEntities ->
                bookEntities.map { it.toBook() }
            }
    }

    override fun isBookFavorite(id: String): Flow<Boolean> {
        return favoriteBookDao
            .getFavoriteBooks()
            .map { bookEntities ->
                bookEntities.any { it.id == id }
            }
    }

    override suspend fun markAsFavorite(book: RemoteBook): EmptyResult<DataError.Local> {
        return try {
            favoriteBookDao.upsert(book.toBookEntity())
            Result.Success(Unit)
        } catch (e: SQLiteException) {
            Result.Error(DataError.Local.DISK_FULL)
        }
    }

    override suspend fun deleteFromFavorites(id: String) {
        favoriteBookDao.deleteFavoriteBook(id)
    }
}