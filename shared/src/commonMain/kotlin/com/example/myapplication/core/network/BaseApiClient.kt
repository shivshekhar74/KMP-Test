package com.example.myapplication.core.network

import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

object ApiConstants {
    const val BASE_URL = "https://dvitacms.intermind.in/"
}

suspend inline fun <reified T> HttpClient.getApi(
    endpoint: String
): NetworkResult<T> {
    return safeApiCall {
        get("${ApiConstants.BASE_URL}$endpoint")
    }
}

suspend inline fun <reified Request, reified Response> HttpClient.postApi(
    endpoint: String,
    body: Request
): NetworkResult<Response> {
    return safeApiCall {
        post("${ApiConstants.BASE_URL}$endpoint") {
            contentType(ContentType.Application.Json)
            setBody(body)
        }
    }
}
