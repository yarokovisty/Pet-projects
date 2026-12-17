package org.yarokovisty.shift_pizza.feature.auth.login.domain.validation.validator

import org.yarokovisty.shift_pizza.util.validation.validate.Validate
import org.yarokovisty.shift_pizza.util.validation.validate.validate

fun <R> isNotBlankValidator(reason: R): Validate<R, String> =
    validate(reason) {
        it.isNotBlank()
    }

fun <R> hasEqualsLengthValidator(reason: R, length: Int): Validate<R, String> =
    validate(reason) {
        it.length == length
    }