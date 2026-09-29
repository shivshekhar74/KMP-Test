package com.example.myapplication.data.remote.home

import com.example.myapplication.core.network.NetworkResult
import com.example.myapplication.core.network.getApi
import com.example.myapplication.core.network.postApi
import com.example.myapplication.data.model.home.CategoryResponse
import com.example.myapplication.data.model.home.OfferResponse
import com.example.myapplication.data.model.home.PostProfileMID
import com.example.myapplication.data.model.home.ProfileResponse
import com.example.myapplication.data.model.home.RecentProductRes
import io.ktor.client.HttpClient

class HomeApiImpl(
    private val client: HttpClient
) : HomeApi {

    companion object {
        private const val BANNERS_ENDPOINT = "mobileapi/getOfferBanners"
        private const val CATEGORIES_ENDPOINT = "mobileapi/getCategoryMaster"
        private const val FEATURED_PRODUCTS_ENDPOINT = "mobileapi/getFeaturedProducts"
        private const val PROFILE_ENDPOINT = "mobileapi/getCustomerDetails"
    }

    override suspend fun getOfferBanners(): NetworkResult<OfferResponse> {
        return client.getApi(BANNERS_ENDPOINT)
    }

    override suspend fun getCategories(): NetworkResult<CategoryResponse> {
        return client.getApi(CATEGORIES_ENDPOINT)
    }

    override suspend fun getFeaturedProducts(): NetworkResult<RecentProductRes> {
        return client.getApi(FEATURED_PRODUCTS_ENDPOINT)
    }

    override suspend fun getProfileData(request: PostProfileMID): NetworkResult<ProfileResponse> {
        return client.postApi(
            endpoint = PROFILE_ENDPOINT,
            body = request
        )
    }
}
