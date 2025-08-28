package com.codingwithyazan.book_app.data.usecases

import com.codingwithyazan.book_app.data.repository.BookRepositoryImpl
import com.codingwithyazan.book_app.domain.base.BookBaseUseCase
import com.codingwithyazan.book_app.domain.core.BaseUseCase
import com.codingwithyazan.book_app.domain.core.ProgressBarState
import com.codingwithyazan.book_app.domain.data.Book
import com.codingwithyazan.book_app.domain.database.entities.BookEntity
import com.codingwithyazan.book_app.domain.repository.BookRepository

class GetBookByIdUseCase(
    bookRepositoryImpl: BookRepositoryImpl,
) : BookBaseUseCase<Int, BookEntity>(bookRepositoryImpl) {
    override val progressBarState = ProgressBarState.ButtonLoading
    override suspend fun execute(params: Int) : BookEntity {
       return bookRepository.getBookById(params)
    }

}