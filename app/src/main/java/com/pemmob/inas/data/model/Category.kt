package com.pemmob.inas.data.model

import com.google.gson.annotations.SerializedName

data class Category(
    val id: Int,
    val name: String,
    val description: String? = null,
    @SerializedName("products_count")
    val productsCount: Int? = null
)
