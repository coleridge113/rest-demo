package com.luna.rest_test.domain.repository

import com.luna.rest_test.domain.model.Coin

interface CoinRepository {
    suspend fun getCoins(): List<Coin>
}
