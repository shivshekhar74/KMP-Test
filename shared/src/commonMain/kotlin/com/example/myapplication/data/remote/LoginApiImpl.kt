package com.example.myapplication.data.remote

import com.example.myapplication.core.network.NetworkResult
import com.example.myapplication.core.network.postApi
import com.example.myapplication.data.model.LoginRequest
import com.example.myapplication.data.model.LoginResponse
import io.ktor.client.HttpClient

class LoginApiImpl(
    private val client: HttpClient
) : LoginApi {

    companion object {
        private const val LOGIN_ENDPOINT = "mobileapi/postLoginAuthentication"
    }

    override suspend fun login(
        request: LoginRequest
    ): NetworkResult<LoginResponse> {
        return client.postApi(
            endpoint = LOGIN_ENDPOINT,
            body = request
        )
    }
}
