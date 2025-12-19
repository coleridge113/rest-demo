package com.luna.rest_test.data.api

import com.luna.rest_test.data.api.dto.CoinDto
import com.luna.rest_test.domain.util.Resource
import retrofit2.http.GET

interface CoinApi {
   
    @GET("v1/coins")
    suspend fun getCoins(): List<CoinDto>

}

