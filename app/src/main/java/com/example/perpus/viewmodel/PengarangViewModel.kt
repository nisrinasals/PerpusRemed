package com.example.perpus.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.perpus.repositori.RepositoriPengarang
import com.example.perpus.room.Pengarang
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PengarangViewModel(
    private val repositoriPengarang: RepositoriPengarang
) : ViewModel() {

    val pengarangList: StateFlow<List<Pengarang>> =
        repositoriPengarang.getAllPengarangStream()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = emptyList()
            )

    fun tambahPengarang(pengarang: Pengarang) {
        viewModelScope.launch {
            repositoriPengarang.insertPengarang(pengarang)
        }
    }
}
