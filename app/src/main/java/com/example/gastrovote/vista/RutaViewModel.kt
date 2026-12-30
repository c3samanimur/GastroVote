package com.example.gastrovote.vista

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.gastrovote.datos.BarRuta
import com.example.gastrovote.datos.GastroVoteDatabase
import com.example.gastrovote.datos.GastroVoteRepositorio
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class OrdenRuta { RUTA, MEDIA, PRECIO }

class RutaViewModel(application: Application) : AndroidViewModel(application) {
    private val repo = GastroVoteRepositorio(
        GastroVoteDatabase.getInstance(application).gastrovoteDao()
    )

    private val _texto = MutableStateFlow("")
    val texto: StateFlow<String> = _texto.asStateFlow()

    private val _orden = MutableStateFlow(OrdenRuta.RUTA)
    val orden: StateFlow<OrdenRuta> = _orden.asStateFlow()

    fun cambiarTexto(nuevo: String) {
        _texto.value = nuevo
    }

    fun ordenar(nuevo: OrdenRuta) {
        _orden.value = nuevo
    }
    fun buscar(texto: String): Flow<List<BarRuta>> = repo.filtrarBarNombre(texto)
}