package com.example.myapplication.core.network

import io.ktor.client.call.body
import io.ktor.client.statement.HttpResponse
import io.ktor.http.isSuccess
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext

suspend inline fun <reified T> safeApiCall(
    crossinline apiCall: suspend () -> HttpResponse
): NetworkResult<T> {
    return withContext(Dispatchers.IO) {
        try {
            val response = apiCall()
            if (response.status.isSuccess()) {
                NetworkResult.Success(response.body<T>())
            } else {
                NetworkResult.Error(
                    message = "HTTP ${response.status.value}: ${response.status.description}"
                )
            }
        } catch (e: Exception) {
            NetworkResult.Error(
                message = e.message ?: "An unexpected error occurred",
                throwable = e
            )
        }
    }
}
