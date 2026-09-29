package com.example.myapplication.data.repository.home

import com.example.myapplication.core.network.NetworkResult
import com.example.myapplication.data.model.home.CategoryResponse
import com.example.myapplication.data.model.home.OfferResponse
import com.example.myapplication.data.model.home.PostProfileMID
import com.example.myapplication.data.model.home.ProfileResponse
import com.example.myapplication.data.model.home.RecentProductRes
import com.example.myapplication.data.remote.home.HomeApi
import com.example.myapplication.domain.repository.home.HomeRepository

class HomeRepositoryImpl(
    private val api: HomeApi
) : HomeRepository {

    override suspend fun getOfferBanners(): NetworkResult<OfferResponse> {
        return api.getOfferBanners()
    }

    override suspend fun getCategories(): NetworkResult<CategoryResponse> {
        return api.getCategories()
    }

    override suspend fun getFeaturedProducts(): NetworkResult<RecentProductRes> {
        return api.getFeaturedProducts()
    }

    override suspend fun getProfileData(customerId: String): NetworkResult<ProfileResponse> {
        return api.getProfileData(PostProfileMID(customer_id = customerId))
    }
}
