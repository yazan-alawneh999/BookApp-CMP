package com.codingwithyazan.book_app.data.usecases

import com.codingwithyazan.book_app.data.local.repository.BookRepositoryImpl
import com.codingwithyazan.book_app.domain.base.BookBaseUseCase
import com.codingwithyazan.book_app.domain.core.ProgressBarState
import com.codingwithyazan.book_app.domain.model.Book

class UpdateBookUseCase(
    bookRepositoryImpl: BookRepositoryImpl,
) : BookBaseUseCase<Book, Unit>(bookRepositoryImpl) {
    override val progressBarState: ProgressBarState = ProgressBarState.ButtonLoading
    override suspend fun execute(params: Book) { bookRepository.updateBook(params) }
}