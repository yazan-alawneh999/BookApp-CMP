package com.codingwithyazan.book_app.data.usecases

import com.codingwithyazan.book_app.data.local.repository.BookRepositoryImpl
import com.codingwithyazan.book_app.domain.base.BookBaseUseCase
import com.codingwithyazan.book_app.domain.core.ProgressBarState
import com.codingwithyazan.book_app.domain.model.SetBookFaviourtParams

class SetFavouritBookUseCase(
    bookRepositoryImpl: BookRepositoryImpl,
) : BookBaseUseCase<SetBookFaviourtParams, Unit>(bookRepositoryImpl) {
    override val progressBarState = ProgressBarState.ButtonLoading
    override suspend fun execute(params: SetBookFaviourtParams) {
        bookRepository.setFavoriteBook(isFavorite =  params.isFavourite, id = params.bookId)
    }

}