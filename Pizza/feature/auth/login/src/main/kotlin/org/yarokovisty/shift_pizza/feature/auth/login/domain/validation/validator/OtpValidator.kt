package org.yarokovisty.shift_pizza.feature.auth.login.domain.validation.validator

import org.yarokovisty.shift_pizza.feature.auth.login.domain.validation.error.OtpValidationError
import org.yarokovisty.shift_pizza.util.validation.validate.Validate
import org.yarokovisty.shift_pizza.util.validation.validated.Validated

class OtpValidator {

    private companion object {
        const val OTP_LENGTH = 6
    }

    fun validate(code: String): Validated<OtpValidationError, String> =
        create().invoke(code)

    private fun create(): Validate<OtpValidationError, String> =
        hasEqualsLengthValidator(OtpValidationError.INVALID_LENGTH, OTP_LENGTH)
}