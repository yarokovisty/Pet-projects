package org.yarokovisty.shift_pizza.feature.auth.login.domain.entity

enum class PhoneParams(
    val prefix: String,
    val pattern: String,
    val length: Int
) {
    RU(prefix = "7", pattern = "(###) ###-##-##", length = 10)
}