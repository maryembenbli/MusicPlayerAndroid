package com.example.localmusicplayer

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun SearchScreen(vm: SearchViewModel, onBack: () -> Unit) {
    val context = LocalContext.current
    val state by vm.state.collectAsState()

    Column(Modifier.fillMaxSize().padding(16.dp)) {

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            IconButton(onClick = {
                Toast.makeText(context, "Back ✅", Toast.LENGTH_SHORT).show()
                onBack()
            }) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Retour")
            }

            OutlinedTextField(
                value = state.query,
                onValueChange = vm::onQueryChange,
                modifier = Modifier.weight(1f),
                label = { Text("Rechercher musique (API)") }
            )

            Button(onClick = vm::search) { Text("Search") }
        }

        Spacer(Modifier.height(10.dp))

        if (state.loading) LinearProgressIndicator(Modifier.fillMaxWidth())
        state.error?.let { Text(it, color = MaterialTheme.colorScheme.error) }

        Spacer(Modifier.height(10.dp))

        LazyColumn(
            modifier = Modifier.fillMaxWidth().weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(state.results) { dz ->
                Card(Modifier.fillMaxWidth()) {
                    Row(
                        Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(dz.title ?: "Sans titre", modifier = Modifier.weight(1f))

                        IconButton(onClick = {
                            vm.add(dz)
                            Toast.makeText(context, "Ajouté ✅", Toast.LENGTH_SHORT).show()
                            onBack() // ✅ يرجع للـ Library مباشرة
                        }) {
                            Icon(Icons.Default.Add, contentDescription = "Ajouter")
                        }
                    }
                }
            }
        }
    }
}