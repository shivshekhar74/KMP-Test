package com.example.myapplication.data.remote

import com.example.myapplication.core.network.NetworkResult
import com.example.myapplication.data.model.LoginRequest
import com.example.myapplication.data.model.LoginResponse

interface LoginApi {
    suspend fun login(
        request: LoginRequest
    ): NetworkResult<LoginResponse>
}
