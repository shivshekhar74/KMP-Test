package com.example.myapplication.data.model

import kotlinx.serialization.Serializable

@Serializable
data class LoginResponse(
    val customer_id: Int? = null,
    val message: String? = null,
    val status: Boolean? = null
)