package com.example.localmusicplayer

import android.content.Context
import android.content.Intent
import androidx.core.content.ContextCompat

object PlayerController {

    fun playEntity(context: Context, t: TrackEntity) {
        val i = Intent(context, PlayerService::class.java).apply {
            action = PlayerService.ACTION_PLAY
            putExtra(PlayerService.EXTRA_TITLE, t.title)
            if (t.source == "LOCAL") {
                putExtra(PlayerService.EXTRA_RES_ID, t.resId ?: 0)
            } else {
                putExtra(PlayerService.EXTRA_URL, t.url)
            }
        }
        ContextCompat.startForegroundService(context, i)
    }

    fun pause(context: Context) {
        context.startService(Intent(context, PlayerService::class.java).apply {
            action = PlayerService.ACTION_PAUSE
        })
    }

    fun play(context: Context, track: LocalTrack) {
        val i = Intent(context, PlayerService::class.java).apply {
            action = PlayerService.ACTION_PLAY
            putExtra(PlayerService.EXTRA_TITLE, track.title)
            putExtra(PlayerService.EXTRA_RES_ID, track.resId)
        }
        ContextCompat.startForegroundService(context, i)
    }

    fun resume(context: Context) {
        context.startService(Intent(context, PlayerService::class.java).apply {
            action = PlayerService.ACTION_RESUME
        })
    }

    fun stop(context: Context) {
        context.startService(Intent(context, PlayerService::class.java).apply {
            action = PlayerService.ACTION_STOP
        })
    }
}