package com.codingwithyazan.book_app.presentation.ui.add_book.add_book_viewmodel

import com.codingwithyazan.book_app.data.usecases.AddBookUseCase
import com.codingwithyazan.book_app.domain.core.BaseViewModel
import com.codingwithyazan.book_app.domain.core.ProgressBarState
import com.codingwithyazan.book_app.domain.data.Book
import com.codingwithyazan.book_app.util.validation.CommonValidators
import com.codingwithyazan.book_app.util.validation.ValidationResult
import com.codingwithyazan.book_app.util.validation.Validator
import org.jetbrains.compose.resources.stringResource

class AddBookViewModel(
    private val addBookUseCase: AddBookUseCase,

    ) : BaseViewModel<AddBookState, AddBookEvents, AddBookActions>() {
    override fun setInitialState(): AddBookState = AddBookState()


    private var authorValidator: ValidationResult = ValidationResult(false)
    private var categoryValidator: ValidationResult = ValidationResult(false)
    private var titleValidator: ValidationResult = ValidationResult(false)
    private var summaryValidator: ValidationResult = ValidationResult(false)
    private var tagsValidator: ValidationResult = ValidationResult(false)
//    private var favoriteValidator: ValidationResult = ValidationResult(true) // favorite might not be required
    private var imageValidator: ValidationResult = ValidationResult(false)


    override fun onTriggerEvent(event: AddBookEvents) {
        when (event) {
            is AddBookEvents.ChangeBookAuthor -> {
             authorValidator = CommonValidators.notEmptyValidator.validate(event.author)
                setState {
                    copy(author = event.author,
                        authorError = authorValidator.errorRes,
                        isAuthorError = !authorValidator.isValid
                    )
                }
            }
            is AddBookEvents.ChangeBookCategory -> {
                 categoryValidator  = CommonValidators.notEmptyValidator.validate(event.category)
                setState {
                    copy(category = event.category,
                        categoryError = categoryValidator.errorRes,
                        isCategoryError = !categoryValidator.isValid)

                }
            }
            is AddBookEvents.ChangeBookFavorite -> setState {

                copy(isFavorite = event.isFavorite)
            }
            is AddBookEvents.ChangeBookImage -> setState {
                imageValidator = CommonValidators.notEmptyValidator.validate(event.image)
                copy(image = event.image,
                    imageError = imageValidator.errorRes,
                    isImageError = !imageValidator.isValid)
            }
            is AddBookEvents.ChangeBookIsFavorite -> setState {
                copy(isFavorite = event.isFavorite)
            }
            is AddBookEvents.ChangeBookSummary -> setState {
                summaryValidator = CommonValidators.notEmptyValidator.validate(event.description)
                copy(summary = event.description,
                    summaryError = summaryValidator.errorRes,
                    isSummaryError = !summaryValidator.isValid)
            }
            is AddBookEvents.ChangeBookTags -> setState {
                tagsValidator = CommonValidators.notEmptyValidator.validate(event.tags)
                copy(tags = event.tags,
                    tagsError = tagsValidator.errorRes,
                    isTagsError = !tagsValidator.isValid)
            }
            is AddBookEvents.ChangeBookTitle -> setState {
                titleValidator = CommonValidators.notEmptyValidator.validate(event.title)
                copy(title = event.title,
                    titleError = titleValidator.errorRes,
                    isTitleError = !titleValidator.isValid)
            }
            is AddBookEvents.AddBook -> addBook(

                Book(
                    author = uiState.value.author,
                    category = uiState.value.category,
                    isFavorite = uiState.value.isFavorite,
                    summary = uiState.value.summary,
                    tags = uiState.value.tags.split(",").map { it.trim() },
                    title = uiState.value.title,
                    image = uiState.value.image
                )
            )
        }
    }

    private fun validateAllFields(): Boolean {
        val authorResult = CommonValidators.notEmptyValidator.validate(uiState.value.author)
        val categoryResult = CommonValidators.notEmptyValidator.validate(uiState.value.category)
        val titleResult = CommonValidators.notEmptyValidator.validate(uiState.value.title)
        val summaryResult = CommonValidators.notEmptyValidator.validate(uiState.value.summary)
        val tagsResult = CommonValidators.notEmptyValidator.validate(uiState.value.tags)
        val imageResult = CommonValidators.notEmptyValidator.validate(uiState.value.image)

        setState {
            copy(
                authorError = authorResult.errorRes,
                categoryError = categoryResult.errorRes,
                titleError = titleResult.errorRes,
                summaryError = summaryResult.errorRes,
                tagsError = tagsResult.errorRes,
                imageError = imageResult.errorRes,
                isAuthorError = !authorResult.isValid,
                isCategoryError = !categoryResult.isValid,
                isTitleError = !titleResult.isValid,
                isSummaryError = !summaryResult.isValid,
                isTagsError = !tagsResult.isValid,
                isImageError = !imageResult.isValid,
            )
        }

        return listOf(
            authorResult, categoryResult, titleResult,
            summaryResult, tagsResult, imageResult
        ).all { it.isValid }
    }

    private fun addBook(book: Book) {

        if (!validateAllFields()) {
            return
        }
        executeUseCase(
            resourceFlow = addBookUseCase(book),
            onLoading = {
                setState {
                    copy(progressBarState = it)
                }
            }, onSuccess = {
                setState {
                    copy(progressBarState = ProgressBarState.Idle)
                }
                sendAction {
                    AddBookActions.ReturnToHome
                }
            },
            onError = {
                setState {
                    copy(progressBarState = ProgressBarState.Idle)
                }
                setError {
                    it
                }
            }
        )
    }
}