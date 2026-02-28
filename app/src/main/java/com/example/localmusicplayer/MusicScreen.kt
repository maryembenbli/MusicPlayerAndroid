package com.example.localmusicplayer

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun MusicScreen() {
    val context = LocalContext.current

    val tracks = remember {
        listOf(
            LocalTrack("Easy On Me - Adele", R.raw.adele_easyonme),
            LocalTrack("teenage dream - Katy Perry_", R.raw.katyperry_teenagedream),
            LocalTrack("Snap - Rosa Linn", R.raw.rosalinn_snap),
            LocalTrack("Snowman - Sia", R.raw.sia_snowman),
            LocalTrack("Kaso - Kinkhamam fik", R.raw.kinkhamam),
            LocalTrack("Badna Nroue - Haifa Wehbe", R.raw.haifawehbe_badnanroue),
            LocalTrack("Kaso - Loumni", R.raw.loumni),
            LocalTrack("Shakira hips don't lie", R.raw.hipsdontlie),
        )
    }

    var nowPlaying by remember { mutableStateOf<String?>(null) }

    // ✅ Track courant (important)
    var currentResId by remember { mutableStateOf<Int?>(null) }

    // ✅ Etat global play/pause pour le track courant
    var isPlaying by remember { mutableStateOf(false) }

    Column(Modifier.fillMaxSize().padding(16.dp)) {

        Text("🎵 Local Music Player", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(8.dp))

        nowPlaying?.let {
            Text("Now playing: $it", style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(8.dp))
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(tracks) { track ->

                val isCurrent = (currentResId == track.resId)

                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(12.dp)) {
                        Text(track.title, style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(10.dp))

                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {

                            // ▶️⏸️ PLAY / PAUSE (toggle)
                            IconButton(onClick = {
                                if (!isCurrent) {
                                    // ✅ nouveau track → play
                                    PlayerController.play(context, track)
                                    currentResId = track.resId
                                    nowPlaying = track.title
                                    isPlaying = true
                                } else {
                                    // ✅ même track → toggle pause/play
                                    if (isPlaying) {
                                        PlayerController.pause(context)
                                        isPlaying = false
                                    } else {
                                        PlayerController.play(context, track) // reprend (rejoue)
                                        isPlaying = true
                                    }
                                }
                            }) {
                                Icon(
                                    imageVector = if (isCurrent && isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                    contentDescription = "Play/Pause"
                                )
                            }

                            // ⏹️ STOP
                            IconButton(onClick = {
                                // stop seulement si c'est le track courant
                                if (isCurrent) {
                                    PlayerController.stop(context)
                                    nowPlaying = null
                                    currentResId = null
                                    isPlaying = false
                                }
                            }) {
                                Icon(
                                    imageVector = Icons.Default.Stop,
                                    contentDescription = "Stop"
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(10.dp))

        Text(
            "✅ La musique continue même si tu quittes l'app (Foreground Service).",
            style = MaterialTheme.typography.bodySmall
        )
    }
}
