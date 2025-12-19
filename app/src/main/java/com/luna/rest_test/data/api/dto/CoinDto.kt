package com.luna.rest_test.data.api.dto

import com.google.gson.annotations.SerializedName

data class CoinDto(
    @SerializedName("id") val coinId: String,
    val name: String,
    val symbol: String,
    val rank: Int,
    @SerializedName("is_new") val isNew: Boolean,
    @SerializedName("is_active") val isActive: Boolean,
    val type: String
)

