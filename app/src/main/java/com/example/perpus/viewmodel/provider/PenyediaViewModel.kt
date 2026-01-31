package com.example.perpus.viewmodel.provider


import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.perpus.repositori.AplikasiPerpus
import com.example.perpus.viewmodel.BukuEditViewModel
import com.example.perpus.viewmodel.BukuEntryViewModel
import com.example.perpus.viewmodel.BukuViewModel
import com.example.perpus.viewmodel.KategoriEditViewModel
import com.example.perpus.viewmodel.KategoriEntryViewModel
import com.example.perpus.viewmodel.KategoriViewModel
import com.example.perpus.viewmodel.PengarangEntryViewModel
import com.example.perpus.viewmodel.PengarangViewModel


object PenyediaViewModel {
    val Factory = viewModelFactory {
        initializer {
            BukuViewModel(aplikasiPerpus().container.repositoriBuku)
        }

        initializer {
            BukuEntryViewModel(aplikasiPerpus().container.repositoriBuku)
        }

        initializer {
            BukuEditViewModel(
                this.createSavedStateHandle(),
                aplikasiPerpus().container.repositoriBuku
            )
        }

        initializer {
            KategoriViewModel(
                aplikasiPerpus().container.repositoriKategori
            )
        }
        initializer {
            KategoriEntryViewModel(
                aplikasiPerpus().container.repositoriKategori
            )
        }
        initializer {
            KategoriEditViewModel(
                this.createSavedStateHandle(),
                aplikasiPerpus().container.repositoriKategori
            )
        }
        initializer {
            PengarangViewModel(
                aplikasiPerpus().container.repositoriPengarang
            )
        }
        initializer {
            PengarangEntryViewModel(
                aplikasiPerpus().container.repositoriPengarang
            )
        }
    }
}

fun CreationExtras.aplikasiPerpus(): AplikasiPerpus =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AplikasiPerpus)
