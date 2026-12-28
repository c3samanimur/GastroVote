package com.example.gastrovote.vista

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.gastrovote.Claves
import com.example.gastrovote.datos.Bar
import com.example.gastrovote.datos.GastroVoteDatabase
import com.example.gastrovote.datos.GastroVoteRepositorio
import com.example.gastrovote.datos.Logro
import com.example.gastrovote.datos.Resena
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ResenaViewModel(
    application: Application,
    savedStateHandle: SavedStateHandle
) : AndroidViewModel(application) {

    private val repo = GastroVoteRepositorio(
        GastroVoteDatabase.getInstance(application).gastrovoteDao()
    )

    private val barIdExtra: Int = savedStateHandle[Claves.EXTRA_BAR] ?: 0
    private val resenaId: Long = savedStateHandle[Claves.EXTRA_ID_RESENA] ?: 0L

    private val _bar = MutableStateFlow<Bar?>(null)
    val bar: StateFlow<Bar?> = _bar.asStateFlow()

    private val _resena = MutableStateFlow<Resena?>(null)
    val resena: StateFlow<Resena?> = _resena.asStateFlow()

    private val _logrosNuevos = MutableStateFlow<List<Logro>>(emptyList())
    val logrosNuevos: StateFlow<List<Logro>> = _logrosNuevos.asStateFlow()

    private val _guardada = MutableStateFlow(false)
    val guardada: StateFlow<Boolean> = _guardada.asStateFlow()

    init {
        viewModelScope.launch {
            val existente = if (resenaId != 0L) repo.obtenerResena(resenaId) else null
            _resena.value = existente
            _bar.value = repo.obtenerBar(existente?.barId ?: barIdExtra)
        }
    }

    fun guardar(resena: Resena) {
        viewModelScope.launch {
            repo.guardarResena(resena)
            _logrosNuevos.value = repo.comprobarLogros()
            _guardada.value = true
        }
    }
}