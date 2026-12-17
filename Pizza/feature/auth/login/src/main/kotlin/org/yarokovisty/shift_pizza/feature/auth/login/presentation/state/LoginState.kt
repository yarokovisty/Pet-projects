package org.yarokovisty.shift_pizza.feature.auth.login.presentation.state

import org.yarokovisty.shift_pizza.component.presentation.State
import org.yarokovisty.shift_pizza.feature.auth.login.domain.entity.Phone
import org.yarokovisty.shift_pizza.feature.auth.login.domain.validation.error.PhoneValidationError

internal sealed interface LoginState : State {

    data class PhoneEnter(
        val phoneInput: PhoneInput,
        val loading: Boolean,
        val error: Boolean,
    ) : LoginState

    data class OtpEnter(
        val code: String,
        val phone: Phone,
        val expireTime: ExpireTime,
        val loginButtonEnabled: Boolean
    ) : LoginState
}

internal data class PhoneInput(
    val phone: Phone,
    val error: PhoneValidationError?,
)

internal sealed interface ExpireTime {
    data class Timer(val value: Long) : ExpireTime

    data object Finished : ExpireTime
}
