package com.luna.rest_test.presentation.screens.coin_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.luna.rest_test.domain.use_case.GetCoinsUseCase
import com.luna.rest_test.domain.util.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

class CoinListViewModel(
    private val getCoinsUseCase: GetCoinsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(CoinListState())
    val state = _state.asStateFlow()
   
    init {  
        getCoins()
    }

    private fun getCoins() {
        getCoinsUseCase().onEach { result ->
            when (result) {
                is Resource.Success -> {
                    _state.value = _state.value.copy(coins = result.data ?: emptyList())
                }
                is Resource.Error -> {
                    _state.value = _state.value.copy(error = result.message ?: "An unexpected error occurred...")
                }
                is Resource.Loading -> {
                    _state.value = _state.value.copy(isLoading = true)
                }
            }
        }.launchIn(viewModelScope)
    }
}
