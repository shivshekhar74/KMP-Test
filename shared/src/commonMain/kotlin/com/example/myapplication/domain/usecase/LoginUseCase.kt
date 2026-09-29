package com.example.myapplication.domain.usecase

import com.example.myapplication.core.network.NetworkResult
import com.example.myapplication.data.model.LoginRequest
import com.example.myapplication.data.model.LoginResponse
import com.example.myapplication.domain.repository.AuthRepository

class LoginUseCase(
    private val repository: AuthRepository
) {

    suspend operator fun invoke(
        email: String,
        password: String
    ): NetworkResult<LoginResponse> {

        if (email.isBlank()) {
            return NetworkResult.Error("Email cannot be blank")
        }

        if (password.isBlank()) {
            return NetworkResult.Error("Password cannot be blank")
        }

        return repository.login(
            LoginRequest(
                customer_username = email.trim(),
                customer_password = password
            )
        )
    }
}
