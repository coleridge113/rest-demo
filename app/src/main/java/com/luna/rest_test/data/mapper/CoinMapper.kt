package com.luna.rest_test.data.mapper

import com.luna.rest_test.domain.model.Coin
import com.luna.rest_test.data.api.dto.CoinDto

fun CoinDto.toModel(): Coin {
    return Coin(
        coinId = this.coinId,
        name = this.name,
        symbol = this.symbol,
        rank = this.rank,
        isNew = this.isNew,
        isActive = this.isActive,
        type = this.type
   )
}
