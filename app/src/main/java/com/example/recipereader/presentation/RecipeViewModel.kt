package com.example.recipereader.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipereader.domain.model.Recipe
import com.example.recipereader.domain.usecase.GetExternalRecipesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class RecipeViewModel(private val getExternalRecipesUseCase: GetExternalRecipesUseCase) : ViewModel() {
    private val TAG = "RecipeViewModel"

    private val _uiState = MutableStateFlow<RecipeUiState>(RecipeUiState.Loading)
    val uiState: StateFlow<RecipeUiState> = _uiState.asStateFlow()

    init {
        loadRecipes()
    }

    fun loadRecipes() {
        viewModelScope.launch {
            Log.d(TAG, "Starting to load recipes...")
            _uiState.value = RecipeUiState.Loading
            try {
                val recipes = getExternalRecipesUseCase()
                Log.d(TAG, "Recipes loaded successfully: ${recipes.size} items")
                _uiState.value = RecipeUiState.Success(recipes)
            } catch (e: Exception) {
                Log.e(TAG, "Failed to load recipes", e)
                _uiState.value = RecipeUiState.Error(e.message ?: "Unknown Error")
            }
        }
    }
}

sealed interface RecipeUiState {
    data object Loading : RecipeUiState
    data class Success(val recipes: List<Recipe>) : RecipeUiState
    data class Error(val message: String) : RecipeUiState
}
