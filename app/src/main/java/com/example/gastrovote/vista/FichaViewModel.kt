package com.example.gastrovote.vista

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.gastrovote.Claves
import com.example.gastrovote.datos.BarConResenas
import com.example.gastrovote.datos.GastroVoteDatabase
import com.example.gastrovote.datos.GastroVoteRepositorio
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FichaViewModel(
    application: Application,
    savedStateHandle: SavedStateHandle
) : AndroidViewModel(application) {

    private val repo = GastroVoteRepositorio(
        GastroVoteDatabase.getInstance(application).gastrovoteDao()
    )

    val barId: Int = savedStateHandle[Claves.EXTRA_BAR] ?: 0

    val barConResenas: StateFlow<BarConResenas?> =
        repo.obtenerBarConResenas(barId).stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

    val media: StateFlow<Double?> =
        repo.obtenerPuntuacionMedia(barId).stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

    fun alternarFavorito() {
        val bar = barConResenas.value?.bar ?: return
        viewModelScope.launch {
            repo.actualizarFavorito(!bar.favorito, bar.id)
        }
    }
}