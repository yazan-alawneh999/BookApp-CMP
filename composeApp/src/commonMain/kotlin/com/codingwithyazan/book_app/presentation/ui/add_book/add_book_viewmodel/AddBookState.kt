package com.codingwithyazan.book_app.presentation.ui.add_book.add_book_viewmodel

import com.codingwithyazan.book_app.domain.core.ProgressBarState
import com.codingwithyazan.book_app.domain.core.ViewState
import org.jetbrains.compose.resources.StringResource

data class AddBookState(
    val progressBarState: ProgressBarState = ProgressBarState.Idle,
    val image: String = "https://r2.erweima.ai/imgcompressed/compressed_c29235854ffdfec1257c539ecfc35783.webp",
    val title: String = "",
    val summary: String = "",
    val isFavorite: Boolean = false,
    val category: String = "",
    val tags: String = "",
    val author: String = "",



    val isTitleError : Boolean = false,
    val titleError : StringResource? = null,

    val isSummaryError : Boolean = false,
    val summaryError : StringResource? = null,

    val isAuthorError : Boolean = false,
    val authorError : StringResource? = null,

    val isCategoryError : Boolean = false,
    val categoryError : StringResource? = null,

    val isTagsError : Boolean = false,
    val tagsError : StringResource? = null,

    val isFavoriteError : Boolean = false,
    val favoriteError :StringResource? = null,

    val isImageError : Boolean = false,
    val imageError :StringResource? = null,




) : ViewState