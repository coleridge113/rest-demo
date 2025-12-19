package com.luna.rest_test.presentation.screens.coin_list

import androidx.lifecycle.ViewModel
import com.luna.rest_test.domain.use_case.GetCoinsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class CoinListViewModel(
    private val getCoinsUseCase: GetCoinsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<CoinListState>(CoinListState())
    val state = _state.asStateFlow()
    
    suspend fun getCoins() {

    }
}
