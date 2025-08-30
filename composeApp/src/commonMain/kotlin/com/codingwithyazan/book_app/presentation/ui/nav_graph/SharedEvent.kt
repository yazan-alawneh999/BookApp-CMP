package com.codingwithyazan.book_app.presentation.ui.nav_graph

import com.codingwithyazan.book_app.domain.busniess.enums.DarkModeOption
import com.codingwithyazan.book_app.domain.core.ViewEvent

sealed class SharedEvent : ViewEvent {
    data class SetDarkMode(val mode : DarkModeOption) : SharedEvent()
    data class ShowDarkModeDialog(val show : Boolean) : SharedEvent()
    data object ApplyDarkMode : SharedEvent()
//    data class selectDarkMode(val mode : DarkModeOption) : SharedEvent()
    object CancelDarkModeDialog : SharedEvent()
}