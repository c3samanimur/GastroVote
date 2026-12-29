package com.example.gastrovote.vista

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.gastrovote.datos.GastroVoteDatabase
import com.example.gastrovote.datos.GastroVoteRepositorio
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class InicioViewModel(application: Application) : AndroidViewModel(application) {
    private val repo = GastroVoteRepositorio(GastroVoteDatabase.getInstance(application).gastrovoteDao())

    val resenadosActualmente: StateFlow<Int> = repo.numBaresResenados.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = 0
    )

    val totalResenados: StateFlow<Int> = repo.bares.map { it.size }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = 0
    )
}