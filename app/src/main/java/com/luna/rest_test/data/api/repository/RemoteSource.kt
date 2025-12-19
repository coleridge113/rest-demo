package com.luna.rest_test.data.repository

import com.luna.rest_test.domain.model.Coin
import com.luna.rest_test.domain.util.Resource

interface RemoteSource {
    suspend fun getCoins(): List<Coin>
}
