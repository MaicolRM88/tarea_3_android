package com.example.myapplication.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.myapplication.data.entities.CategoriaEntity
import com.example.myapplication.data.entities.EventoEntity
import com.example.myapplication.data.local.dao.EventMasterDao

@Database(entities = [CategoriaEntity::class, EventoEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun eventMasterDao(): EventMasterDao

    companion object {
        @Volatile
        private var Instance: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, AppDatabase::class.java, "event_master_db")
                    .build()
                    .also { Instance = it }
            }
        }
    }
}
