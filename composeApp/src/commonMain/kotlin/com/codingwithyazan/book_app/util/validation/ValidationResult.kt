package com.codingwithyazan.book_app.util.validation

import org.jetbrains.compose.resources.StringResource


data class ValidationResult(
    val isValid: Boolean,
     val errorRes: StringResource? = null
)
