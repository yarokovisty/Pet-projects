package org.yarokovisty.shift_pizza.feature.auth.login.data.datasource

import io.ktor.client.HttpClient
import org.yarokovisty.shift_pizza.component.network.ktor.post
import org.yarokovisty.shift_pizza.feature.auth.login.data.model.SignInDTO
import org.yarokovisty.shift_pizza.feature.auth.login.data.model.SignInRequest


internal class AuthRemoteDataSource(private val client: HttpClient) {

    suspend fun signIn(body: SignInRequest): SignInDTO =
        client.post("/api/auth/sign-in", body)
}