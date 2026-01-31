package com.example.perpus.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.perpus.repositori.RepositoriBuku
import com.example.perpus.room.Buku
import kotlinx.coroutines.launch

class BukuEditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoriBuku: RepositoriBuku
) : ViewModel() {

    private val idBuku: Int =
        checkNotNull(savedStateHandle["idBuku"])

    var uiState by mutableStateOf(BukuUiState())
        private set

    init {
        viewModelScope.launch {
            repositoriBuku.getBukuById(idBuku)?.let {
                uiState = it.toUiState()
            }
        }
    }

    fun updateBuku() {
        if (uiState.isValid) {
            viewModelScope.launch {
                repositoriBuku.updateBuku(
                    uiState.detail.toEntity()
                )
            }
        }
    }
}

fun Buku.toUiState(): BukuUiState =
    BukuUiState(
        detail = BukuDetail(
            id = idBuku,
            judul = judul
        ),
        isValid = true
    )
