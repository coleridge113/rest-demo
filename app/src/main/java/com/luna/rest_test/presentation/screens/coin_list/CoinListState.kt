package com.luna.rest_test.presentation.screens.coin_list

import com.luna.rest_test.domain.model.Coin

data class CoinListState(
    val isLoading: Boolean = false,
    val coins: List<Coin> = emptyList(),
    val error: String = ""
)
