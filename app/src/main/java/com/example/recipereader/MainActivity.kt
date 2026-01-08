package com.example.recipereader

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.recipereader.data.RecipeRepositoryImpl
import com.example.recipereader.data.source.RecipeDataSource
import com.example.recipereader.domain.usecase.GetExternalRecipesUseCase
import com.example.recipereader.presentation.RecipeListScreen
import com.example.recipereader.presentation.RecipeViewModel
import com.example.recipereader.ui.theme.RecipeReaderTheme

class MainActivity : ComponentActivity() {

    private val viewModel: RecipeViewModel by viewModels {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val dataSource = RecipeDataSource(contentResolver)
                val repository = RecipeRepositoryImpl(dataSource)
                val useCase = GetExternalRecipesUseCase(repository)
                return RecipeViewModel(useCase) as T
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            RecipeReaderTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    RecipeListScreen(
                        viewModel = viewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}