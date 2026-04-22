package com.example.doit

data class Provider(
    val name: String,
    val rating: String,
    val reviews: String,
    val serviceType: String,
    val price: String,
    val imageRes: Int,
    val phoneNumber: String // Add this field
)