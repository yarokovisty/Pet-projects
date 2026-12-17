package org.yarokovisty.shift_pizza.feature.auth.login.domain.repository

interface OtpRepository {

    suspend fun create(phone: String): Long
}
