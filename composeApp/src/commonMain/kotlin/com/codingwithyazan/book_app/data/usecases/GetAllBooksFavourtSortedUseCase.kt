package com.codingwithyazan.book_app.data.usecases

import com.codingwithyazan.book_app.data.local.repository.BookRepositoryImpl
import com.codingwithyazan.book_app.domain.base.FlowBookBaseUseCase
import com.codingwithyazan.book_app.domain.core.ProgressBarState
import com.codingwithyazan.book_app.domain.database.entities.BookEntity
import kotlinx.coroutines.flow.Flow

class GetAllBooksFavourtSortedUseCase(
    bookRepositoryImpl: BookRepositoryImpl,
) : FlowBookBaseUseCase<Unit, List<BookEntity>>(bookRepositoryImpl) {
    override val progressBarState = ProgressBarState.ButtonLoading

    override fun execute(params: Unit): Flow<List<BookEntity>> {
        return bookRepository.readAllBooksSortedByFavorite()
    }
}