package com.example.perpus.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.perpus.repositori.RepositoriBuku
import com.example.perpus.room.Buku
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class BukuViewModel(
    private val repositoriBuku: RepositoriBuku
) : ViewModel() {

    val bukuList: StateFlow<List<Buku>> =
        repositoriBuku.getAllBukuStream()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = emptyList()
            )

    fun softDeleteBuku(buku: Buku) {
        viewModelScope.launch {
            repositoriBuku.softDeleteBuku(buku)
        }
    }
}
