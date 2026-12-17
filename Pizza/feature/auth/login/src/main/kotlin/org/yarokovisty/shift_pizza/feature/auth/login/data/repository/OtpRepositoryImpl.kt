package org.yarokovisty.shift_pizza.feature.auth.login.data.repository

import org.yarokovisty.shift_pizza.feature.auth.login.data.datasource.OtpRemoteDataSource
import org.yarokovisty.shift_pizza.feature.auth.login.data.model.OtpRequest
import org.yarokovisty.shift_pizza.feature.auth.login.domain.repository.OtpRepository

internal class OtpRepositoryImpl(
    private val remoteDataSource: OtpRemoteDataSource,
) : OtpRepository {

    override suspend fun create(phone: String): Long {
        val body = OtpRequest(phone)
        return remoteDataSource.create(body).retryDelay
    }
}
