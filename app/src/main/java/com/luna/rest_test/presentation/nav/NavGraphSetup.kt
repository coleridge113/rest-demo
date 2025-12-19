package com.luna.rest_test.presentation.nav

import androidx.navigation.NavController
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import com.luna.rest_test.presentation.screens.coin_list.CoinListRoute
import com.luna.rest_test.presentation.screens.coin_list.CoinListViewModel
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun NavGraphSetup(
    navController: NavController
) {
    SharedTransitionLayout {
        NavHost(
            navController = navController,
            startDestination = Routes.CoinListRoute,
            enterTransition = {
                slideIntoContainer(
                    AnimatedContentTransitionScope.SlideDirection.Left,
                    animationSpec = tween(300)
                )
            },
            exitTransition = {
                slideOutOfContainer(
                    AnimatedContentTransitionScope.SlideDirection.Left,
                    animationSpec = tween(300)
                )
            },
            popEnterTransition = {
                slideIntoContainer(
                    AnimatedContentTransitionScope.SlideDirection.Right,
                    animationSpec = tween(300)
                )
            },
            popExitTransition = {
                slideOutOfContainer(
                    AnimatedContentTransitionScope.SlideDirection.Right,
                    animationSpec = tween(300)
                )
            }
        ) {
            composable<Routes.CoinListRoute> {
                val viewModel: CoinListViewModel = koinViewModel()
                CoinListRoute(
                    navController = navController,
                    viewModel = viewModel
                )
            }
        }
    }
}
