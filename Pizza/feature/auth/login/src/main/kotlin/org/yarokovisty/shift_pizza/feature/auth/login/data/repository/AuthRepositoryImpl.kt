package org.yarokovisty.shift_pizza.feature.auth.login.data.repository

import org.yarokovisty.shift_pizza.feature.auth.login.data.datasource.AuthRemoteDataSource
import org.yarokovisty.shift_pizza.feature.auth.login.data.model.SignInRequest
import org.yarokovisty.shift_pizza.feature.auth.login.domain.repository.AuthRepository

internal class AuthRepositoryImpl(
    private val authRemoteDataSource: AuthRemoteDataSource,
) : AuthRepository {

    override suspend fun signIn(phoneNumber: String, otpCode: String) {
        val body = SignInRequest(phoneNumber, otpCode)
        val token = authRemoteDataSource.signIn(body).token

        // TODO добавить сохранение токена
    }
}