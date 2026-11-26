package com.example.thecheezery.data.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.thecheezery.data.database.entity.ProductComboEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductoComboDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProductCombo(productCombo: ProductComboEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProductCombos(productCombos: List<ProductComboEntity>)

    @Delete
    suspend fun deleteProductCombo(productCombo: ProductComboEntity)

    @Query("SELECT * FROM ProductCombo")
    fun getAllProductCombos(): Flow<List<ProductComboEntity>>
}
