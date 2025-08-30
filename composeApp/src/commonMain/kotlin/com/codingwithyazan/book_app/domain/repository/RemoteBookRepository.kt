package com.codingwithyazan.book_app.domain.repository

import com.codingwithyazan.book_app.domain.core.DataError
import com.codingwithyazan.book_app.domain.core.EmptyResult
import com.codingwithyazan.book_app.domain.model.RemoteBook
import kotlinx.coroutines.flow.Flow

interface RemoteBookRepository {
    suspend fun searchBooks(query: String): com.codingwithyazan.book_app.domain.core.Result<List<RemoteBook>, DataError.Remote>
    suspend fun getBookDescription(bookId: String): com.codingwithyazan.book_app.domain.core.Result<String?, DataError>

    fun getFavoriteBooks(): Flow<List<RemoteBook>>
    fun isBookFavorite(id: String): Flow<Boolean>
    suspend fun markAsFavorite(book: RemoteBook): EmptyResult<DataError.Local>
    suspend fun deleteFromFavorites(id: String)
}