package com.example.perpus.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.perpus.repositori.RepositoriBuku
import com.example.perpus.room.Buku
import kotlinx.coroutines.launch

class BukuEntryViewModel(
    private val repositoriBuku: RepositoriBuku
) : ViewModel() {

    var uiState by mutableStateOf(BukuUiState())
        private set

    fun updateUiState(detail: BukuDetail) {
        uiState = BukuUiState(
            detail = detail,
            isValid = validasi(detail)
        )
    }

    private fun validasi(detail: BukuDetail): Boolean =
        detail.judul.isNotBlank()

    fun saveBuku() {
        if (uiState.isValid) {
            viewModelScope.launch {
                repositoriBuku.insertBuku(
                    uiState.detail.toEntity()
                )
            }
        }
    }
}

data class BukuUiState(
    val detail: BukuDetail = BukuDetail(),
    val isValid: Boolean = false
)

data class BukuDetail(
    val id: Int = 0,
    val judul: String = ""
)

fun BukuDetail.toEntity(): Buku = Buku(
    idBuku = id,
    judul = judul,
    isDeleted = false
)
