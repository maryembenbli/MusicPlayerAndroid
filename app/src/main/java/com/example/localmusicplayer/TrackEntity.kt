package com.example.localmusicplayer

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tracks")
data class TrackEntity(
    @PrimaryKey val id: String,      // ex: "local_adele" ou "api_82715364"
    val title: String,
    val source: String,              // "LOCAL" or "URL"
    val resId: Int? = null,          // pour LOCAL (raw)
    val url: String? = null          // pour URL (preview)
)
