package com.codingwithyazan.book_app.data.usecases

import com.codingwithyazan.book_app.data.repository.BookRepositoryImpl
import com.codingwithyazan.book_app.domain.base.BookBaseUseCase
import com.codingwithyazan.book_app.domain.base.FlowBookBaseUseCase
import com.codingwithyazan.book_app.domain.core.FlowUseCase
import com.codingwithyazan.book_app.domain.core.ProgressBarState
import com.codingwithyazan.book_app.domain.database.entities.BookEntity
import com.codingwithyazan.book_app.domain.repository.BookRepository
import kotlinx.coroutines.flow.Flow

class GetAllBooksUseCase(bookRepositoryImpl: BookRepositoryImpl)
    : FlowBookBaseUseCase<Unit, List<BookEntity>>(bookRepositoryImpl) {
    override fun execute(params: Unit): Flow<List<BookEntity>> {
       return bookRepository.readAllBooks()
    }

    override val progressBarState: ProgressBarState = ProgressBarState.FullScreenLoading
}