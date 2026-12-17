package org.yarokovisty.shift_pizza.feature.auth.login.data.datasource

import io.ktor.client.HttpClient
import org.yarokovisty.shift_pizza.component.network.ktor.post
import org.yarokovisty.shift_pizza.feature.auth.login.data.model.OtpDTO
import org.yarokovisty.shift_pizza.feature.auth.login.data.model.OtpRequest

internal class OtpRemoteDataSource(private val client: HttpClient) {

    suspend fun create(body: OtpRequest): OtpDTO =
        client.post("/api/otps/otp", body)
}
