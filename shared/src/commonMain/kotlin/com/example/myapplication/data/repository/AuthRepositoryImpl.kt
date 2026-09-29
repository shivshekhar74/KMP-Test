package com.example.myapplication.data.repository

import com.example.myapplication.core.network.NetworkResult
import com.example.myapplication.data.model.LoginRequest
import com.example.myapplication.data.model.LoginResponse
import com.example.myapplication.data.remote.LoginApi
import com.example.myapplication.domain.repository.AuthRepository

class AuthRepositoryImpl(
    private val loginApi: LoginApi
) : AuthRepository {

    override suspend fun login(
        request: LoginRequest
    ): NetworkResult<LoginResponse> {
        return loginApi.login(request)
    }
}
