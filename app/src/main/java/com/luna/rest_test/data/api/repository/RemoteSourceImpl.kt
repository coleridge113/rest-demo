package com.luna.rest_test.data.api.repository

import com.luna.rest_test.domain.model.Coin
import com.luna.rest_test.data.repository.RemoteSource
import com.luna.rest_test.data.api.CoinApi
import com.luna.rest_test.data.mapper.toModel

class RemoteSourceImpl(
    private val api: CoinApi
) : RemoteSource {

    override suspend fun getCoins(): List<Coin> {
        return api.getCoins().map { dto ->
            dto.toModel()
        }
    }
}
