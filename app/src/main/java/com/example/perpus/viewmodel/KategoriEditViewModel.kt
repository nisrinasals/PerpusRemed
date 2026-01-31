package com.example.perpus.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.perpus.repositori.RepositoriKategori
import kotlinx.coroutines.launch

class KategoriEditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoriKategori: RepositoriKategori
) : ViewModel() {

    private val idKategori: Int =
        checkNotNull(savedStateHandle["idKategori"])

    var uiState by mutableStateOf(KategoriUiState())
        private set

    init {
        viewModelScope.launch {
            repositoriKategori.getKategoriById(idKategori)?.let {
                uiState = it.toUiState()
            }
        }
    }

    fun updateUiState(detail: KategoriDetail) {
        uiState = KategoriUiState(
            detail = detail,
            isValid = detail.nama.isNotBlank()
        )
    }

    fun updateKategori() {
        if (uiState.isValid) {
            viewModelScope.launch {
                repositoriKategori.updateKategori(
                    uiState.detail.toEntity()
                )
            }
        }
    }
}
