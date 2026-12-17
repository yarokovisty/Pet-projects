package org.yarokovisty.shift_pizza.feature.auth.login.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class SignInRequest(
    @SerialName("phone")
    val phoneNumber: String,
    @SerialName("code")
    val otpCode: String,
)