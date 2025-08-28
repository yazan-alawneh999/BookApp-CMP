package com.codingwithyazan.book_app.util.validation

import bookapp.composeapp.generated.resources.Res
import bookapp.composeapp.generated.resources.*
import org.jetbrains.compose.resources.StringResource

object CommonValidators {

    val notEmptyValidator  : Validator<String> = Validator<String> { value ->
        if (value.isBlank()) ValidationResult(false, Res.string.error_required)
        else ValidationResult(true)
    }

    val emailValidator = Validator<String> { value ->
        val regex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")
        when {
            value.isBlank() -> ValidationResult(false, Res.string.error_email_required)
            !regex.matches(value) -> ValidationResult(false, Res.string.error_invalid_email)
            else -> ValidationResult(true)
        }
    }

    val phoneValidator = Validator<String> { value ->
        val regex = Regex("^[+]?[0-9]{10,13}$")
        when {
            value.isBlank() -> ValidationResult(false, Res.string.error_phone_required)
            !regex.matches(value) -> ValidationResult(false, Res.string.error_invalid_phone)
            else -> ValidationResult(true)
        }
    }

    val passwordValidator = Validator<String> { value ->
        val hasLetter = value.any { it.isLetter() }
        val hasDigit = value.any { it.isDigit() }
        when {
            value.isBlank() -> ValidationResult(false, Res.string.error_password_required)
            value.length < 6 -> ValidationResult(false, Res.string.error_password_short)
            !hasLetter -> ValidationResult(false, Res.string.error_password_letter)
            !hasDigit -> ValidationResult(false, Res.string.error_password_digit)
            else -> ValidationResult(true)
        }
    }

    fun <T> combineValidators(vararg validators: Validator<T>): Validator<T> {
        return Validator { value ->
            for (validator in validators) {
                val result = validator.validate(value)
                if (!result.isValid) return@Validator result
            }
            ValidationResult(true)
        }
    }
}

fun Validator<String>.copyWithError( newErrorRes: StringResource): Validator<String> {
    return Validator { value ->
        val result = this.validate(value)       // call original validator
        if (!result.isValid)
            result.copy(errorRes = newErrorRes) // override errorRes
        else
            ValidationResult(true)
    }
}
