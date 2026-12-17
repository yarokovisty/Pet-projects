package org.yarokovisty.shift_pizza.feature.auth.login.domain.entity

data class Phone(
    val number: String,
    val params: PhoneParams,
) {
    val fullNumber: String
        get() = params.prefix + number
}
