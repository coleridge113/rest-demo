package com.luna.rest_test.presentation.nav

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.luna.rest_test.presentation.screens.coin_list.CoinListRoute
import com.luna.rest_test.presentation.screens.coin_list.CoinListViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun NavGraphSetup(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Routes.CoinListRoute
    ) {
        composable<Routes.CoinListRoute> {
            val viewModel: CoinListViewModel = koinViewModel()
            CoinListRoute(
                navController = navController,
                viewModel = viewModel
            )
        }

        composable<Routes.CoinListRoute> {
            val viewModel:  CoinListViewModel = koinViewModel()
            CoinListRoute(
                navController = navController,
                viewModel = viewModel
            )
        }
    }
}
