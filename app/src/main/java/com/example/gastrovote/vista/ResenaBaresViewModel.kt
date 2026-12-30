package com.example.gastrovote.vista

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.gastrovote.datos.Bar
import com.example.gastrovote.datos.GastroVoteDatabase
import com.example.gastrovote.datos.GastroVoteRepositorio
import com.example.gastrovote.datos.Resena
import com.example.gastrovote.datos.ResenaConBar
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MisResenasViewModel(application: Application) : AndroidViewModel(application) {

    private val repo = GastroVoteRepositorio(
        GastroVoteDatabase.getInstance(application).gastrovoteDao()
    )

    private val _filtro = MutableStateFlow<Int?>(null)
    val filtro: StateFlow<Int?> = _filtro.asStateFlow()

    val bares: StateFlow<List<Bar>> = repo.bares.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val resenas: StateFlow<List<ResenaConBar>> = repo.resenasConBar.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun filtrar(barId: Int?) {
        _filtro.value = barId
    }

    fun borrar(resena: Resena) {
        viewModelScope.launch {
            repo.eliminarResena(resena)
            repo.comprobarLogros()
        }
    }
    fun restaurar(resena: Resena) {
        viewModelScope.launch {
            repo.insertarResena(resena)
            repo.comprobarLogros()
        }
    }
}