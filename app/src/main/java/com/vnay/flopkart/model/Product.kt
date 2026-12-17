package com.vnay.flopkart.model

data class Product(
    // id:S, name:S, price:D,imageUrl:String, categoryId:String
    val id: String = "",
    val name:String = "",
    val price: Double = 0.0,
    val imageUrl:String = "",
    val categoryId:String = "",
    val productDescription:String = ""
)
