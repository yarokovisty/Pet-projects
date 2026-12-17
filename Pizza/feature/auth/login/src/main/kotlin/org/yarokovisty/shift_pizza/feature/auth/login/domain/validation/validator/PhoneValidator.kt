package org.yarokovisty.shift_pizza.feature.auth.login.domain.validation.validator

import org.yarokovisty.shift_pizza.feature.auth.login.domain.entity.Phone
import org.yarokovisty.shift_pizza.feature.auth.login.domain.validation.error.PhoneValidationError
import org.yarokovisty.shift_pizza.util.validation.validate.Validate
import org.yarokovisty.shift_pizza.util.validation.validate.plus
import org.yarokovisty.shift_pizza.util.validation.validated.Validated

class PhoneValidator {

    fun validate(phone: Phone): Validated<PhoneValidationError, String> =
        create(phone.params.length).invoke(phone.number)

    private fun create(length: Int): Validate<PhoneValidationError, String> =
        isNotBlankValidator(PhoneValidationError.EMPTY) +
                hasEqualsLengthValidator(PhoneValidationError.INVALID_LENGTH, length)
}