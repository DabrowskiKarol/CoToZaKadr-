package com.cotozakadr.app.data.remote

import kotlinx.serialization.Serializable
import retrofit2.http.GET

@Serializable
object EmptyPayload

interface CotoZaKadrApiService {
    @GET("challenge/daily")
    suspend fun getDailyChallenge(): EmptyPayload
}
