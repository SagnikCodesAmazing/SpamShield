package com.example.spamshield.api

import retrofit2.http.Body
import retrofit2.http.POST

data class SpamRequest(
    val text: String
)

data class SpamResponse(
    val prediction: String,
    val confidence: Double
)

interface SpamApi {

    @POST("/predict")
    suspend fun predictSpam(
        @Body request: SpamRequest
    ): SpamResponse
}