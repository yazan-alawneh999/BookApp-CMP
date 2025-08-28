package com.codingwithyazan.book_app.presentation.ui.home.home_viewmodel

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.viewModelScope
import com.codingwithyazan.book_app.data.repository.BookRepositoryImpl
import com.codingwithyazan.book_app.data.usecases.GetAllBooksFavourtSortedUseCase
import com.codingwithyazan.book_app.data.usecases.GetAllBooksUseCase
import com.codingwithyazan.book_app.domain.core.BaseViewModel
import com.codingwithyazan.book_app.domain.core.ProgressBarState
import com.codingwithyazan.book_app.domain.repository.BookRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class HomeViewModel(
    private val getAllBooksFlowUseCase: GetAllBooksUseCase,
    private val getAllBooksFavourtSortedUseCase: GetAllBooksFavourtSortedUseCase,
) : BaseViewModel<HomeState, HomeEvents, HomeActions>() {

    override fun setInitialState(): HomeState = HomeState()


    init {
        loadBooks()
    }

    override fun onTriggerEvent(event: HomeEvents) {
        when (event) {
            HomeEvents.ToggelFavourit -> {
                toggleFavourit()
                loadBooks()
            }
        }
    }

    private fun loadBooks() {
        viewModelScope.launch {

            uiState
                .map { it.isFavourit }
                .distinctUntilChanged()
                .collectLatest { isFavorite ->
                    if (isFavorite) {
//                    bookRepositoryImpl.readAllBooksSortedByFavorite()
                        executeUseCase(
                            getAllBooksFavourtSortedUseCase(Unit)
                            , onLoading = {
                                setState {
                                    copy(progressBarState = it)
                                }
                            },
                            onSuccess = {
                                setState {
                                    copy(books = it, progressBarState = ProgressBarState.Idle)
                                }
                            },
                            onError = {
                                setState {
                                    copy(progressBarState = ProgressBarState.Idle)
                                }
                                setError {
                                    it
                                }
                            })
                    } else {
//                    bookRepositoryImpl.readAllBooks()
                        executeUseCase(
                            getAllBooksFlowUseCase(Unit), onLoading = {
                                setState {
                                    copy(progressBarState = it)
                                }
                            },
                            onSuccess = {
                                setState {
                                    copy(books = it, progressBarState = ProgressBarState.Idle)
                                }
                            },
                            onError = {
                                setState {
                                    copy(progressBarState = ProgressBarState.Idle)
                                }
                                setError {
                                    it
                                }
                            })
                    }

//                booksFlow.collectLatest { books ->
//                    setState {
//                        copy(books = books, progressBarState = ProgressBarState.Idle)
//                    }
//                }
                }
        }
    }


    private fun toggleFavourit() {
        setState {
            copy(isFavourit = !isFavourit)
        }

    }
}