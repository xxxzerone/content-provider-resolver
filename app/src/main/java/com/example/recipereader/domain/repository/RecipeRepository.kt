package com.example.recipereader.domain.repository

import com.example.recipereader.domain.model.Recipe

interface RecipeRepository {
    suspend fun getRecipes(): List<Recipe>
}
