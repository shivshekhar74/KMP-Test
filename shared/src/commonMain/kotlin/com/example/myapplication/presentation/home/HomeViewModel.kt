package com.example.myapplication.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.core.network.onSuccess
import com.example.myapplication.domain.usecase.home.GetHomeDataUseCase
import com.example.myapplication.domain.usecase.home.GetProfileUseCase
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    private val getHomeDataUseCase: GetHomeDataUseCase,
    private val getProfileUseCase: GetProfileUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadHomeData()
    }

    fun loadHomeData(customerId: String = "") {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            val bannersDeferred = async { getHomeDataUseCase.getBanners() }
            val categoriesDeferred = async { getHomeDataUseCase.getCategories() }
            val productsDeferred = async { getHomeDataUseCase.getFeaturedProducts() }

            val bannersResult = bannersDeferred.await()
            val categoriesResult = categoriesDeferred.await()
            val productsResult = productsDeferred.await()

            _uiState.update { state ->
                var updatedState = state.copy(isLoading = false)

                bannersResult.onSuccess { response ->
                    updatedState = updatedState.copy(banners = response.data ?: emptyList())
                }

                categoriesResult.onSuccess { response ->
                    updatedState = updatedState.copy(categories = response.data ?: emptyList())
                }

                productsResult.onSuccess { response ->
                    updatedState = updatedState.copy(featuredProducts = response.data ?: emptyList())
                }

                updatedState
            }

            if (customerId.isNotBlank()) {
                loadUserProfile(customerId)
            }
        }
    }

    fun loadUserProfile(customerId: String) {
        viewModelScope.launch {
            getProfileUseCase(customerId).onSuccess { response ->
                response.data?.let { profile ->
                    _uiState.update {
                        it.copy(
                            customerId = profile.customer_id ?: customerId,
                            customerName = profile.customer_name ?: "Guest User",
                            profileImage = profile.profile_image
                        )
                    }
                }
            }
        }
    }

    fun onTabSelected(tab: HomeTab) {
        _uiState.update { it.copy(selectedTab = tab) }
    }

    fun toggleWishlist(productId: String) {
        _uiState.update { state ->
            val updatedProducts = state.featuredProducts.map { item ->
                if (item.product_id == productId) {
                    item.copy(is_wishlist = !(item.is_wishlist ?: false))
                } else {
                    item
                }
            }
            val newWishlistCount = updatedProducts.count { it.is_wishlist == true }
            state.copy(
                featuredProducts = updatedProducts,
                wishlistCount = newWishlistCount
            )
        }
    }
}
