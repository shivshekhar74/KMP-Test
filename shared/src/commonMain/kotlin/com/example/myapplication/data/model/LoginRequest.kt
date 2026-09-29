package com.example.myapplication.data.model

import kotlinx.serialization.Serializable

@Serializable
data class LoginRequest(
    val customer_username: String,
    val customer_password: String
)