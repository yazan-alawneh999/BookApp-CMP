package com.codingwithyazan.book_app.data.remote.network

import com.codingwithyazan.book_app.data.dto.BookWorkDto
import com.codingwithyazan.book_app.data.dto.SearchResponseDto
import com.codingwithyazan.book_app.domain.core.DataError
import com.codingwithyazan.book_app.domain.core.Result

interface RemoteBookDataSource {
    suspend fun searchBooks(
        query: String,
        resultLimit: Int? = null
    ): Result<SearchResponseDto, DataError.Remote>

    suspend fun getBookDetails(bookWorkId: String): Result<BookWorkDto, DataError.Remote>
}