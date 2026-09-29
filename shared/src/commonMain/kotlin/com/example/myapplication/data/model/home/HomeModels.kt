package com.example.myapplication.data.model.home

import kotlinx.serialization.Serializable

@Serializable
data class OfferBanner(
    val id: String? = null,
    val banner_image: String? = null,
    val title: String? = null
)

@Serializable
data class OfferResponse(
    val status: Boolean? = null,
    val message: String? = null,
    val data: List<OfferBanner>? = emptyList()
)

@Serializable
data class CategoryItem(
    val category_id: String? = null,
    val category_name: String? = null,
    val category_image: String? = null
)

@Serializable
data class CategoryResponse(
    val status: Boolean? = null,
    val message: String? = null,
    val data: List<CategoryItem>? = emptyList()
)

@Serializable
data class ProductItem(
    val product_id: String? = null,
    val product_name: String? = null,
    val price: String? = null,
    val special_price: String? = null,
    val image: String? = null,
    val is_wishlist: Boolean? = false
)

@Serializable
data class RecentProductRes(
    val status: Boolean? = null,
    val message: String? = null,
    val data: List<ProductItem>? = emptyList()
)

@Serializable
data class ApiCustomerId(
    val customer_id: String
)
