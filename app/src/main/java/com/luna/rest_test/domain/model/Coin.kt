package com.luna.rest_test.domain.model

data class Coin(
    val coinId: String,
    val name: String,
    val symbol: String,
    val rank: Int,
    val isNew: Boolean,
    val isActive: Boolean,
    val type: String
)

