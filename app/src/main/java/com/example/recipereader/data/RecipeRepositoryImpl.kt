package com.example.recipereader.data

import android.util.Log
import com.example.recipereader.data.mapper.toRecipe
import com.example.recipereader.data.source.RecipeDataSource
import com.example.recipereader.domain.model.Recipe
import com.example.recipereader.domain.repository.RecipeRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class RecipeRepositoryImpl(private val dataSource: RecipeDataSource) : RecipeRepository {
    private val TAG = "RecipeRepositoryImpl"

    override suspend fun getRecipes(): List<Recipe> = withContext(Dispatchers.IO) {
        val recipes = mutableListOf<Recipe>()
        try {
            dataSource.getRecipesCursor()?.use { cursor ->
                while (cursor.moveToNext()) {
                    recipes.add(cursor.toRecipe())
                }
            }
            Log.d(TAG, "Successfully mapped ${recipes.size} recipes")
        } catch (e: Exception) {
            Log.e(TAG, "Error during mapping: ${e.message}", e)
            throw e
        }
        recipes
    }
}
