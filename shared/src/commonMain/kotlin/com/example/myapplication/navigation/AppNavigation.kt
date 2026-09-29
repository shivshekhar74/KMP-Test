package com.example.myapplication.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.core.createHttpClient
import com.example.myapplication.data.remote.LoginApiImpl
import com.example.myapplication.data.remote.home.HomeApiImpl
import com.example.myapplication.data.repository.AuthRepositoryImpl
import com.example.myapplication.data.repository.home.HomeRepositoryImpl
import com.example.myapplication.domain.usecase.LoginUseCase
import com.example.myapplication.domain.usecase.home.GetHomeDataUseCase
import com.example.myapplication.domain.usecase.home.GetProfileUseCase
import com.example.myapplication.presentation.getstarted.GetStartedScreen
import com.example.myapplication.presentation.getstarted.GetStartedViewModel
import com.example.myapplication.presentation.home.HomeScreen
import com.example.myapplication.presentation.home.HomeViewModel
import com.example.myapplication.presentation.login.LoginScreen
import com.example.myapplication.presentation.login.LoginViewModel

object Routes {
    const val GET_STARTED = "get_started"
    const val LOGIN = "login"
    const val HOME = "home"
}

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.GET_STARTED
    ) {

        composable(Routes.GET_STARTED) {

            val viewModel = GetStartedViewModel()

            GetStartedScreen(
                viewModel = viewModel,
                onGetStartedClick = {
                    navController.navigate(Routes.LOGIN)
                }
            )
        }

        composable(Routes.LOGIN) {

            val viewModel = remember {
                val httpClient = createHttpClient()
                val loginApi = LoginApiImpl(httpClient)
                val authRepository = AuthRepositoryImpl(loginApi)
                val loginUseCase = LoginUseCase(authRepository)
                LoginViewModel(loginUseCase)
            }

            LoginScreen(
                viewModel = viewModel,
                onLoginSuccess = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.GET_STARTED) { inclusive = true }
                    }
                },
                onSignUpClick = {
                    // Navigate to sign up
                },
                onForgotPasswordClick = {
                    // Navigate to forgot password
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Routes.HOME) {

            val viewModel = remember {
                val httpClient = createHttpClient()
                val homeApi = HomeApiImpl(httpClient)
                val homeRepository = HomeRepositoryImpl(homeApi)
                val getHomeDataUseCase = GetHomeDataUseCase(homeRepository)
                val getProfileUseCase = GetProfileUseCase(homeRepository)
                HomeViewModel(getHomeDataUseCase, getProfileUseCase)
            }

            HomeScreen(
                viewModel = viewModel,
                onProductClick = { productId ->
                    // Navigate to product details
                },
                onCategoryClick = { categoryId ->
                    // Navigate to category products
                },
                onCartClick = {
                    // Navigate to cart
                },
                onWishlistClick = {
                    // Navigate to wishlist
                },
                onTryOnClick = {
                    // Navigate to AR Try-On feature
                }
            )
        }
    }
}
