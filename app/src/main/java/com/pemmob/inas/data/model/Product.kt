package com.pemmob.inas.data.model

import com.google.gson.annotations.SerializedName

data class Product(
    val id: Int,
    val name: String,
    val price: Double, 
    val img: String,
    @SerializedName("category_id")
    val categoryId: Int,
    val description: String? = null,
    val stock: Int = 0
)
