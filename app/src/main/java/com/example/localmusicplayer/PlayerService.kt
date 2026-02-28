package com.example.localmusicplayer

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer

class PlayerService : Service() {

    private lateinit var player: ExoPlayer

    private var currentTitle: String = "Lecture"
    private var isPlayingNow: Boolean = false



    override fun onCreate() {
        super.onCreate()
        player = ExoPlayer.Builder(this).build()

        // Notification initiale
        startForeground(NOTIF_ID, buildNotification("Prêt", isPlaying = false))
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {

            ACTION_PLAY -> {

                val title = intent.getStringExtra(EXTRA_TITLE) ?: "Lecture"
                currentTitle = title

                val url = intent.getStringExtra(EXTRA_URL)
                val resId = intent.getIntExtra(EXTRA_RES_ID, 0)

                if (!url.isNullOrBlank()) {
                    player.setMediaItem(MediaItem.fromUri(Uri.parse(url)))
                    player.prepare()
                } else if (resId != 0) {
                    val uri = Uri.parse("android.resource://$packageName/$resId")
                    player.setMediaItem(MediaItem.fromUri(uri))
                    player.prepare()
                }

                player.play()
                startForeground(NOTIF_ID, buildNotification(currentTitle, isPlaying = true))
            }

            ACTION_PAUSE -> {
                player.pause()
                isPlayingNow = false
                startForeground(NOTIF_ID, buildNotification(currentTitle, isPlaying = false))
            }

            ACTION_RESUME -> {
                // reprend sans recharger le morceau
                player.play()
                isPlayingNow = true
                startForeground(NOTIF_ID, buildNotification(currentTitle, isPlaying = true))
            }

            ACTION_STOP -> {
                player.stop()
                player.clearMediaItems()
                isPlayingNow = false
                currentTitle = "Arrêt"
                startForeground(NOTIF_ID, buildNotification("Arrêt", isPlaying = false))
            }
        }

        return START_STICKY
    }

    override fun onDestroy() {
        player.release()
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null

    private fun buildNotification(title: String, isPlaying: Boolean): Notification {
        createChannelIfNeeded()

        val playPauseAction = if (isPlaying) {
            NotificationCompat.Action(
                android.R.drawable.ic_media_pause,
                "Pause",
                pendingServiceIntent(ACTION_PAUSE)
            )
        } else {
            NotificationCompat.Action(
                android.R.drawable.ic_media_play,
                "Play",
                pendingServiceIntent(ACTION_RESUME)
            )
        }

        val stopAction = NotificationCompat.Action(
            android.R.drawable.ic_menu_close_clear_cancel ,

            "Stop",
            pendingServiceIntent(ACTION_STOP)
        )

        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("Local Music Player")
            .setContentText(title)
            .setSmallIcon(android.R.drawable.ic_media_play)
            .setOngoing(isPlaying) // si playing => notif persistante
            .setOnlyAlertOnce(true)
            .addAction(playPauseAction)
            .addAction(stopAction)
            .build()
    }

    private fun pendingServiceIntent(action: String): PendingIntent {
        val intent = Intent(this, PlayerService::class.java).apply { this.action = action }
        val flags = PendingIntent.FLAG_UPDATE_CURRENT or
                (if (Build.VERSION.SDK_INT >= 23) PendingIntent.FLAG_IMMUTABLE else 0)
        return PendingIntent.getService(this, action.hashCode(), intent, flags)
    }

    private fun createChannelIfNeeded() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val nm = getSystemService(NotificationManager::class.java)
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Lecture audio",
                NotificationManager.IMPORTANCE_LOW
            )
            nm.createNotificationChannel(channel)
        }
    }

    companion object {
        const val ACTION_PLAY = "PLAY"
        const val ACTION_PAUSE = "PAUSE"
        const val ACTION_RESUME = "RESUME"
        const val ACTION_STOP = "STOP"

        const val EXTRA_RES_ID = "RES_ID"
        const val EXTRA_TITLE = "TITLE"

        const val EXTRA_URL = "URL"

        private const val CHANNEL_ID = "player_channel"
        private const val NOTIF_ID = 1
    }
}
