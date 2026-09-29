package com.example.myapplication.domain.usecase.home

import com.example.myapplication.core.network.NetworkResult
import com.example.myapplication.data.model.home.ProfileResponse
import com.example.myapplication.domain.repository.home.HomeRepository

class GetProfileUseCase(
    private val repository: HomeRepository
) {
    suspend operator fun invoke(customerId: String): NetworkResult<ProfileResponse> {
        return repository.getProfileData(customerId)
    }
}
