package com.codingwithyazan.book_app.domain.core

sealed class Resource<out T>(

) {

    data class Success<out T>(val data: T) : Resource<T>()
    data class Error<out T>(val error : UIComponent) : Resource<T>()
    data class Loading<out T>(val progressBarState: ProgressBarState) : Resource<T>()
}
