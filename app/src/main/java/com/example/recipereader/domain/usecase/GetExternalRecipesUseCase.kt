package com.example.recipereader.domain.usecase

import com.example.recipereader.domain.model.Recipe
import com.example.recipereader.domain.repository.RecipeRepository

class GetExternalRecipesUseCase(private val repository: RecipeRepository) {
    suspend operator fun invoke(): List<Recipe> {
        return repository.getRecipes()
    }
}
