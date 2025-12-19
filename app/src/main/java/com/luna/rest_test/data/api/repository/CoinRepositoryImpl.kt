package com.luna.rest_test.data.repository

import com.luna.rest_test.domain.model.Coin
import com.luna.rest_test.domain.repository.CoinRepository

class CoinRepositoryImpl(
    private val remoteSource: RemoteSource
) : CoinRepository {
    override suspend fun getCoins(): List<Coin> {
        return remoteSource.getCoins()
    }
}
