package com.codingwithyazan.book_app.domain.core

import com.codingwithyazan.book_app.domain.data.Alert
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.onStart

abstract class FlowUseCase<Params, Result> {
    operator fun invoke(params: Params): Flow<Resource<Result>> {
        return execute(params)
            .map<Result, Resource<Result>> {
                Resource.Success(it)
            }
            .onStart { emit(Resource.Loading(progressBarState)) }
            .catch { e ->
                emit(Resource.Error(UIComponent.Dialog(Alert(title = null, message = e.message))))
            }
    }

    abstract val progressBarState: ProgressBarState
    protected abstract fun execute(params: Params): Flow<Result>
}
