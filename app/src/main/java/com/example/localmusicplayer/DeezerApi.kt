package com.example.localmusicplayer

import retrofit2.http.GET
import retrofit2.http.Query

interface DeezerApi {
    @GET("search")
    suspend fun search(@Query("q") q: String): DeezerResponse
}