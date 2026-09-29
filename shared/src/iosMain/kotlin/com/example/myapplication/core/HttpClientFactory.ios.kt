package com.example.myapplication.core

import io.ktor.client.plugins.logging.DEFAULT
import io.ktor.client.plugins.logging.Logger

actual val httpClientLogger: Logger = Logger.DEFAULT
