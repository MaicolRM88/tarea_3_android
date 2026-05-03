package com.example.myapplication.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.entities.CategoriaEntity
import com.example.myapplication.data.entities.EventoEntity
import com.example.myapplication.data.repository.EventRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EventViewModel @Inject constructor(
    private val repository: EventRepository
) : ViewModel() {

    val categorias: StateFlow<List<CategoriaEntity>> = repository.obtenerTodasCategorias()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    var nombreCategoria by mutableStateOf("")
    var tituloEvento by mutableStateOf("")
    var descEvento by mutableStateOf("")

    fun addCategoria() {
        if (nombreCategoria.isNotEmpty()) {
            viewModelScope.launch {
                repository.insertarCategoria(CategoriaEntity(nombreCategoria))
                nombreCategoria = ""
            }
        }
    }

    fun addEvento(catSeleccionada: String) {
        if (tituloEvento.isNotEmpty() && descEvento.isNotEmpty()) {
            viewModelScope.launch {
                repository.insertarEvento(
                    EventoEntity(
                        titulo = tituloEvento,
                        descripcion = descEvento,
                        categoriaNombre = catSeleccionada
                    )
                )
                tituloEvento = ""
                descEvento = ""
            }
        }
    }

    fun getEventosPorCategoria(catNombre: String): Flow<List<EventoEntity>> {
        return repository.obtenerEventos(catNombre)
    }
}
