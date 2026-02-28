package com.example.localmusicplayer

import com.google.gson.annotations.SerializedName

data class DeezerResponse(
    @SerializedName("data") val data: List<DzTrack> = emptyList()
)

data class DzTrack(
    @SerializedName("id") val id: Long? = null,
    @SerializedName("title") val title: String? = null,
    @SerializedName("preview") val preview: String? = null
)