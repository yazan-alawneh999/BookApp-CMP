package com.codingwithyazan.book_app.domain.core

import com.codingwithyazan.book_app.domain.model.Alert
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

abstract class BaseUseCase<Params, Result> {
    abstract suspend fun execute(params: Params): Result
    abstract val progressBarState: ProgressBarState


    operator fun invoke(params: Params): Flow<Resource<Result>> {
        return flow {
            try {
                emit(Resource.Loading(progressBarState))
                val result = execute(params)
                emit(Resource.Success(result))

            } catch (e: Exception) {
                e.printStackTrace()
                emit(
                    Resource.Error(
                        UIComponent.Dialog(
                            Alert(
                                title = null,
                                message = e.message,

                                )
                        )
                    )
                )

            } finally {
                emit(Resource.Loading(ProgressBarState.Idle))
            }
        }
    }
}