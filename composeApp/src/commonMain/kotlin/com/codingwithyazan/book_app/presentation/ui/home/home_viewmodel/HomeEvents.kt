package com.codingwithyazan.book_app.presentation.ui.home.home_viewmodel

import com.codingwithyazan.book_app.domain.core.ViewEvent

sealed class HomeEvents  : ViewEvent{
    object ToggelFavourit : HomeEvents()
}