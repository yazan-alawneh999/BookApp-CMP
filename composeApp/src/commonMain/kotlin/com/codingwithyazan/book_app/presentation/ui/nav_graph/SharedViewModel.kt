package com.codingwithyazan.book_app.presentation.ui.nav_graph

import androidx.lifecycle.viewModelScope
import com.codingwithyazan.book_app.domain.busniess.enums.DarkModeOption
import com.codingwithyazan.book_app.domain.core.BaseViewModel
import com.codingwithyazan.book_app.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SharedViewModel(
    private val settingsRepository: SettingsRepository,
) : BaseViewModel<SharedState, SharedEvent, Nothing>() {
    override fun setInitialState(): SharedState = SharedState()

    val darkModeOption: StateFlow<DarkModeOption> =
        settingsRepository
            .getDarkMode()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(),
                initialValue = DarkModeOption.SYSTEM_DEFAULT
            )


    override fun onTriggerEvent(event: SharedEvent) {
        when (event) {
            is SharedEvent.SetDarkMode -> {
//                setDarkMode(event.mode)
                setState {
                    copy(
                        selectedDarkMode = event.mode
                    )

                }
            }

            SharedEvent.ApplyDarkMode -> {
                setState {
                    copy(showDarkModeDialog = false)
                }
                setDarkMode(uiState.value.selectedDarkMode)
            }

            SharedEvent.CancelDarkModeDialog -> {
                setState {
                    copy(showDarkModeDialog = false)
                }
            }

            is SharedEvent.ShowDarkModeDialog -> {
                setState {
                    copy(showDarkModeDialog = event.show)
                }
            }
        }
    }


    private fun setDarkMode(mode: DarkModeOption) {
        viewModelScope.launch {
            settingsRepository.setDarkMode(mode)

        }
    }
}