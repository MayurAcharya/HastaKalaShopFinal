package com.example.hastakalashopfinal

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class Product(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val productName: String,

    val color: String,

    var quantity: Int,

    val price: Double,

    var soldCount: Int = 0
)