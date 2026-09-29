package com.example.myapplication.domain.repository

import com.example.myapplication.core.network.NetworkResult
import com.example.myapplication.data.model.LoginRequest
import com.example.myapplication.data.model.LoginResponse

interface AuthRepository {
    suspend fun login(
        request: LoginRequest
    ): NetworkResult<LoginResponse>
}
