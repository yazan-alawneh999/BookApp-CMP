package com.codingwithyazan.book_app.util.validation

fun interface Validator<T> {
    fun validate(value: T): ValidationResult
}