package com.example.thecheezery.data.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.thecheezery.data.database.entity.ComboEntity
import com.example.thecheezery.data.database.relation.ComboWithProducts
import kotlinx.coroutines.flow.Flow

@Dao
interface ComboDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCombo(combo: ComboEntity): Long

    @Update
    suspend fun updateCombo(combo: ComboEntity)

    @Delete
    suspend fun deleteCombo(combo: ComboEntity)

    @Query("SELECT * FROM combos")
    fun getAllCombos(): Flow<List<ComboEntity>>

    @Transaction
    @Query("SELECT * FROM combos")
    fun getCombosWithProducts(): Flow<List<ComboWithProducts>>
}
