package com.example.thecheezery.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.thecheezery.data.database.dao.ComboDAO
import com.example.thecheezery.data.database.dao.ProductoDAO
import com.example.thecheezery.data.database.dao.ProductoComboDAO
import com.example.thecheezery.data.database.entity.ComboEntity
import com.example.thecheezery.data.database.entity.ProductComboEntity
import com.example.thecheezery.data.database.entity.ProductEntity

@Database(
    entities = [
        ProductEntity::class,
        ComboEntity::class,
        ProductComboEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun productoDao(): ProductoDAO
    abstract fun comboDao(): ComboDAO
    abstract fun productoComboDao(): ProductoComboDAO

    companion object{
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase{
            return INSTANCE ?: synchronized(this){
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "cheezery.db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
