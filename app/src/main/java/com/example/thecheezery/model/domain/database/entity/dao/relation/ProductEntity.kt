package com.example.thecheezery.model.domain.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class ProductEntity (

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "idProduct")
    val id: Int = 0,

    @ColumnInfo(name = "nameProduct")
    val name: String,

    @ColumnInfo(name = "priceProdcut")
    val price: Float,

    @ColumnInfo(name = "imageProduct")
    val image: String? = null,

    @ColumnInfo(name = "descriptionProduct")
    val description: String? = null
)


