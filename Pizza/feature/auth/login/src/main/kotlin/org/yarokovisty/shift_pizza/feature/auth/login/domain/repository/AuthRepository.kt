package org.yarokovisty.shift_pizza.feature.auth.login.domain.repository


interface AuthRepository {

    suspend fun signIn(phoneNumber: String, otpCode: String)
}