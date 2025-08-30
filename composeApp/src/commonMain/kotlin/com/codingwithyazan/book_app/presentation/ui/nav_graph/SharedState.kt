package com.codingwithyazan.book_app.presentation.ui.nav_graph

import com.codingwithyazan.book_app.domain.busniess.enums.DarkModeOption
import com.codingwithyazan.book_app.domain.core.ProgressBarState
import com.codingwithyazan.book_app.domain.core.ViewState

data class SharedState(
   val  progressBarStatus : ProgressBarState = ProgressBarState.Idle,
   val selectedDarkMode : DarkModeOption = DarkModeOption.SYSTEM_DEFAULT,
   val showDarkModeDialog : Boolean = false,
) : ViewState{
}