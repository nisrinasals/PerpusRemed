package com.example.perpus.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.perpus.repositori.RepositoriPengarang
import com.example.perpus.room.Pengarang
import kotlinx.coroutines.launch

class PengarangEntryViewModel(
    private val repositoriPengarang: RepositoriPengarang
) : ViewModel() {

    var uiState by mutableStateOf(PengarangUiState())
        private set

    fun updateUiState(detail: PengarangDetail) {
        uiState = PengarangUiState(
            detail = detail,
            isValid = validasi(detail)
        )
    }

    private fun validasi(detail: PengarangDetail): Boolean =
        detail.nama.isNotBlank()

    fun savePengarang() {
        if (uiState.isValid) {
            viewModelScope.launch {
                repositoriPengarang.insertPengarang(
                    uiState.detail.toEntity()
                )
            }
        }
    }
}


data class PengarangUiState(
    val detail: PengarangDetail = PengarangDetail(),
    val isValid: Boolean = false
)

data class PengarangDetail(
    val id: Int = 0,
    val nama: String = ""
)

fun PengarangDetail.toEntity(): Pengarang =
    Pengarang(
        idPengarang = id,
        nama = nama
    )
