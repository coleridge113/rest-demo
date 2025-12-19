package com.luna.rest_test.presentation.nav

import kotlinx.serialization.Serializable

@Serializable
sealed class Routes() {

    @Serializable
    data object CoinListRoute : Routes()
}
