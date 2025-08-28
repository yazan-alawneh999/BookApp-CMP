package com.codingwithyazan.book_app.data.usecases

import com.codingwithyazan.book_app.data.repository.BookRepositoryImpl
import com.codingwithyazan.book_app.domain.base.BookBaseUseCase
import com.codingwithyazan.book_app.domain.core.BaseUseCase
import com.codingwithyazan.book_app.domain.core.ProgressBarState
import com.codingwithyazan.book_app.domain.repository.BookRepository

class DeleteBookUseCase(
    bookRepositoryImpl: BookRepositoryImpl,
) : BookBaseUseCase<Int, Unit>(bookRepositoryImpl) {
    override val progressBarState: ProgressBarState = ProgressBarState.ButtonLoading
    override suspend fun execute(params: Int) {
        bookRepository.deleteBook(params)
    }
}