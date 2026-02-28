package com.example.localmusicplayer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.localmusicplayer.ui.theme.LocalMusicPlayerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = AppDb.create(this)
        val repo = MusicRepository(db.trackDao())
        val libraryVm = LibraryViewModel(repo)
        val searchVm = SearchViewModel(repo)

        setContent {
            MaterialTheme {
                AppNav(libraryVm, searchVm)   // ✅ obligatoire
            }
        }
    }
}