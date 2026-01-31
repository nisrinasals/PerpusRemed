package com.example.perpus.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.perpus.repositori.RepositoriKategori
import kotlinx.coroutines.launch

class KategoriEntryViewModel(
    private val repositoriKategori: RepositoriKategori
) : ViewModel() {

    var uiState by mutableStateOf(KategoriUiState())
        private set

    fun updateUiState(detail: KategoriDetail) {
        uiState = KategoriUiState(
            detail = detail,
            isValid = detail.nama.isNotBlank()
        )
    }

    fun saveKategori() {
        if (uiState.isValid) {
            viewModelScope.launch {
                repositoriKategori.insertKategori(
                    uiState.detail.toEntity()
                )
            }
        }
    }
}
