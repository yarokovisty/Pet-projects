package org.yarokovisty.shift_pizza.feature.auth.login.presentation.state

import org.yarokovisty.shift_pizza.feature.auth.login.domain.entity.Phone
import org.yarokovisty.shift_pizza.feature.auth.login.domain.entity.PhoneParams
import org.yarokovisty.shift_pizza.feature.auth.login.domain.validation.error.PhoneValidationError

internal fun getPhoneEnter(): LoginState.PhoneEnter =
    LoginState.PhoneEnter(
        phoneInput = getPhoneInput(),
        loading = false,
        error = false,
    )

private fun getPhoneInput(): PhoneInput =
    PhoneInput(
        phone = Phone(number = "", params = PhoneParams.RU),
        error = null
    )

internal fun LoginState.inputPhoneNumber(phoneNumber: String): LoginState.PhoneEnter =
    (this as LoginState.PhoneEnter).copy(
        phoneInput = phoneInput.copy(
            phone = phoneInput.phone.copy(number = phoneNumber),
            error = null
        )
    )

internal fun LoginState.getPhoneFieldInvalid(error: PhoneValidationError): LoginState.PhoneEnter =
    (this as LoginState.PhoneEnter).copy(
        phoneInput = phoneInput.copy(error = error)
    )

internal fun LoginState.setLoadingOtpCode(): LoginState.PhoneEnter =
    (this as LoginState.PhoneEnter).copy(loading = true)

internal fun LoginState.showPhoneEnterErrorDialog(): LoginState.PhoneEnter =
    (this as LoginState.PhoneEnter).copy(loading = false, error = true)

internal fun LoginState.closePhoneEnterErrorDialog(): LoginState.PhoneEnter =
    (this as LoginState.PhoneEnter).copy(error = false)

internal fun LoginState.getOtpEnter(phone: Phone, expireTime: Long): LoginState.OtpEnter =
    LoginState.OtpEnter(
        code = "",
        phone = phone,
        expireTime = ExpireTime.Timer(expireTime),
        loginButtonEnabled = false
    )

internal fun LoginState.tickOtpTimer(expireTime: Long): LoginState.OtpEnter =
    (this as LoginState.OtpEnter).copy(
        expireTime = ExpireTime.Timer(expireTime)
    )

internal fun LoginState.finishOtpTimer(): LoginState.OtpEnter =
    (this as LoginState.OtpEnter).copy(
        expireTime = ExpireTime.Finished
    )

internal fun LoginState.inputOtpCode(code: String, buttonEnabled: Boolean): LoginState.OtpEnter =
    (this as LoginState.OtpEnter).copy(code = code, loginButtonEnabled = buttonEnabled)
