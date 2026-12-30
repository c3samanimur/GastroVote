package com.example.gastrovote.vista

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.gastrovote.datos.BarRuta
import com.example.gastrovote.datos.GastroVoteDatabase
import com.example.gastrovote.datos.GastroVoteRepositorio
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class FavoritosViewModel(application: Application) : AndroidViewModel(application) {
    private val repo = GastroVoteRepositorio(
        GastroVoteDatabase.getInstance(application).gastrovoteDao()
    )
    val bares: StateFlow<List<BarRuta>> = repo.favoritosEnRuta.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )
}