package com.example.recipereader.domain.model

data class Recipe(
    val id: Int,
    val category: String,
    val name: String,
    val image: String,
    val chef: String,
    val time: String,
    val rating: Double
)
