package com.example.myapplication.data.local.dao

import androidx.room.*
import com.example.myapplication.data.entities.CategoriaEntity
import com.example.myapplication.data.entities.EventoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface EventMasterDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarCategoria(categoria: CategoriaEntity)

    @Query("SELECT * FROM categorias")
    fun obtenerCategorias(): Flow<List<CategoriaEntity>>

    @Insert
    suspend fun insertarEvento(evento: EventoEntity)

    @Query("SELECT * FROM eventos WHERE categoriaNombre = :catNombre")
    fun obtenerEventosPorCategoria(catNombre: String): Flow<List<EventoEntity>>

    @Delete
    suspend fun borrarEvento(evento: EventoEntity)
}
