package com.example.myapplication.domain.repository.home

import com.example.myapplication.core.network.NetworkResult
import com.example.myapplication.data.model.home.CategoryResponse
import com.example.myapplication.data.model.home.OfferResponse
import com.example.myapplication.data.model.home.ProfileResponse
import com.example.myapplication.data.model.home.RecentProductRes

interface HomeRepository {
    suspend fun getOfferBanners(): NetworkResult<OfferResponse>
    suspend fun getCategories(): NetworkResult<CategoryResponse>
    suspend fun getFeaturedProducts(): NetworkResult<RecentProductRes>
    suspend fun getProfileData(customerId: String): NetworkResult<ProfileResponse>
}
