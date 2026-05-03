package com.example.myapplication.data.repository

import com.example.myapplication.data.local.dao.EventMasterDao
import com.example.myapplication.data.entities.CategoriaEntity
import com.example.myapplication.data.entities.EventoEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface EventRepository {
    fun obtenerTodasCategorias(): Flow<List<CategoriaEntity>>
    suspend fun insertarCategoria(categoria: CategoriaEntity)
    fun obtenerEventos(catNombre: String): Flow<List<EventoEntity>>
    suspend fun insertarEvento(evento: EventoEntity)
}

class EventRepositoryImpl @Inject constructor(
    private val dao: EventMasterDao
) : EventRepository {
    override fun obtenerTodasCategorias() = dao.obtenerCategorias()
    override suspend fun insertarCategoria(categoria: CategoriaEntity) = dao.insertarCategoria(categoria)
    override fun obtenerEventos(catNombre: String) = dao.obtenerEventosPorCategoria(catNombre)
    override suspend fun insertarEvento(evento: EventoEntity) = dao.insertarEvento(evento)
}