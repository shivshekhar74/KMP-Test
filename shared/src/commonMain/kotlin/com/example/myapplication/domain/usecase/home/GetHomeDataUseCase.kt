package com.example.myapplication.domain.usecase.home

import com.example.myapplication.core.network.NetworkResult
import com.example.myapplication.data.model.home.CategoryResponse
import com.example.myapplication.data.model.home.OfferResponse
import com.example.myapplication.data.model.home.RecentProductRes
import com.example.myapplication.domain.repository.home.HomeRepository

class GetHomeDataUseCase(
    private val repository: HomeRepository
) {
    suspend fun getBanners(): NetworkResult<OfferResponse> = repository.getOfferBanners()
    suspend fun getCategories(): NetworkResult<CategoryResponse> = repository.getCategories()
    suspend fun getFeaturedProducts(): NetworkResult<RecentProductRes> = repository.getFeaturedProducts()
}
