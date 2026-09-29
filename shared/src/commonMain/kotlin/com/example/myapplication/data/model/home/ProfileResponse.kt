package com.example.myapplication.data.model.home

import kotlinx.serialization.Serializable

@Serializable
data class ProfileData(
    val customer_id: String? = null,
    val customer_name: String? = null,
    val email: String? = null,
    val mobile: String? = null,
    val profile_image: String? = null
)

@Serializable
data class ProfileResponse(
    val status: Boolean? = null,
    val message: String? = null,
    val data: ProfileData? = null
)
