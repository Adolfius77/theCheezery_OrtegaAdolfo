package com.example.thecheezery.model.domain.database.entity.dao.relation

import androidx.room.ColumnInfo
import androidx.room.PrimaryKey

data class ComboEntity (
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "idCombo")
    val id: Int = 0,

    @ColumnInfo(name = "nameCombo")
    val name: String,

    @ColumnInfo(name = "priceCombo")
    val price: Float
)


