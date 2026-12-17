package org.yarokovisty.shift_pizza.feature.auth.login.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class OtpDTO(
    @SerialName("retryDelay")
    val retryDelay: Long,
)
