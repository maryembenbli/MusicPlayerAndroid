package com.example.localmusicplayer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class SearchUiState(
    val query: String = "",
    val loading: Boolean = false,
    val results: List<DzTrack> = emptyList(),
    val error: String? = null
)

class SearchViewModel(private val repo: MusicRepository) : ViewModel() {
    private val _state = MutableStateFlow(SearchUiState())
    val state: StateFlow<SearchUiState> = _state

    fun onQueryChange(q: String) { _state.value = _state.value.copy(query = q) }

    fun search() {
        val q = _state.value.query.trim()
        if (q.isBlank()) return

        viewModelScope.launch {
            _state.value = _state.value.copy(loading = true, error = null)
            try {
                val res = repo.searchOnline(q)
                _state.value = _state.value.copy(loading = false, results = res)
            } catch (e: Exception) {
                _state.value = _state.value.copy(loading = false, error = e.toString())
            }
        }
    }

    fun add(dz: DzTrack) {
        viewModelScope.launch { repo.addOnline(dz) }
    }
}