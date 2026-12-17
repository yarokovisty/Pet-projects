package org.yarokovisty.shift_pizza.feature.auth.login.presentation.intent

import org.yarokovisty.shift_pizza.component.presentation.Intent

internal sealed interface LoginIntent : Intent {

    data class ChangePhoneNumber(val phoneNumber: String) : LoginIntent

    data object RequestOtpCode : LoginIntent

    data object ClosePhoneEnterErrorDialog : LoginIntent

    data class ChangeOtpCode(val code: String) : LoginIntent

    data object SignIn : LoginIntent
}