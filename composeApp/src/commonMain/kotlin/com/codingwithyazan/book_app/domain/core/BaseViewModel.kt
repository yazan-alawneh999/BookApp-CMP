package com.codingwithyazan.book_app.domain.core

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

//Use StateFlow for UI state, SharedFlow for events, and Channel for one-time actions/effects.
abstract class BaseViewModel<UiState : ViewState, Event : ViewEvent, SingleAction : ViewSingleAction> :
    ViewModel() {
    abstract fun setInitialState(): UiState
    abstract fun onTriggerEvent(event: Event)

    private val initialState: UiState by lazy { setInitialState() }
    private val _uiState = MutableStateFlow<UiState>(initialState)
    val uiState = _uiState.asStateFlow()


    private val _event = MutableSharedFlow<Event>()

    private val _action: Channel<SingleAction> = Channel()
    val action = _action.receiveAsFlow()


    private val _errors: Channel<UIComponent> = Channel()
    val errors = _errors.receiveAsFlow()

    init {
        subscribeToEvents()
    }

    protected fun setEvent(event: Event) {
        viewModelScope.launch {
            _event.emit(event)
        }
    }

    private fun subscribeToEvents() {
        viewModelScope.launch {
            _event.collect { event ->
                onTriggerEvent(event)
            }
        }
    }

    protected fun sendAction(builder: () -> SingleAction) {
        val actionValue = builder()
        viewModelScope.launch {
            _action.send(actionValue)
        }
    }

    protected fun setState(reducer: UiState.() -> UiState) {
        val newState = uiState.value.reducer()
        _uiState.update { newState }
    }


    protected fun setError(builder: () -> UIComponent) {
        val effectValue = builder()
        viewModelScope.launch {
            _errors.send(effectValue)

        }
    }

    fun <T> executeUseCase(
        resourceFlow: Flow<Resource<T>>,
        onSuccess: (T?) -> Unit,
        onError: (UIComponent) -> Unit,
        onLoading: (ProgressBarState) -> Unit,
        ) {
        viewModelScope.launch {
            resourceFlow.collectLatest{ result ->
                when (result) {
                    is Resource.Success -> onSuccess(result.data)
                    is Resource.Error -> onError(result.error)
                    is Resource.Loading -> onLoading(result.progressBarState)

                }
            }
        }

    }


}