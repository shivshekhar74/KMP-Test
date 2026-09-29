package com.example.myapplication.presentation.home

import com.example.myapplication.data.model.home.CategoryItem
import com.example.myapplication.data.model.home.OfferBanner
import com.example.myapplication.data.model.home.ProductItem

data class HomeUiState(
    val isLoading: Boolean = false,
    val customerId: String = "",
    val customerName: String = "Guest User",
    val profileImage: String? = null,
    val cartCount: Int = 0,
    val wishlistCount: Int = 0,
    val banners: List<OfferBanner> = emptyList(),
    val categories: List<CategoryItem> = emptyList(),
    val featuredProducts: List<ProductItem> = emptyList(),
    val selectedTab: HomeTab = HomeTab.HOME,
    val errorMessage: String? = null,
    val isArLoading: Boolean = false,
    val showArUnsupportedDialog: Boolean = false
)

enum class HomeTab {
    HOME,
    EXPLORE,
    SEARCH,
    ORDERS,
    TRY_ON
}
