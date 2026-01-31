package com.example.perpus.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.perpus.repositori.RepositoriKategori
import com.example.perpus.room.Kategori
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn

class KategoriViewModel(
    private val repositoriKategori: RepositoriKategori
) : ViewModel() {

    val kategoriRoot =
        repositoriKategori.getRootKategoriStream()
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5_000),
                emptyList()
            )
}

data class KategoriUiState(
    val detail: KategoriDetail = KategoriDetail(),
    val isValid: Boolean = false
)

data class KategoriDetail(
    val id: Int = 0,
    val nama: String = "",
    val parentId: Int? = null
)

fun KategoriDetail.toEntity(): Kategori =
    Kategori(
        idKategori = id,
        nama = nama,
        parentId = parentId,
        isDeleted = false
    )

fun Kategori.toUiState(): KategoriUiState =
    KategoriUiState(
        detail = KategoriDetail(
            id = idKategori,
            nama = nama,
            parentId = parentId
        ),
        isValid = true
    )
