package com.example.recipereader.data.mapper

import android.database.Cursor
import com.example.recipereader.data.RecipeContract
import com.example.recipereader.domain.model.Recipe

fun Cursor.toRecipe(): Recipe {
    val id = getInt(getColumnIndexOrThrow(RecipeContract.Columns.ID))
    val category = getString(getColumnIndexOrThrow(RecipeContract.Columns.CATEGORY))
    val name = getString(getColumnIndexOrThrow(RecipeContract.Columns.NAME))
    val image = getString(getColumnIndexOrThrow(RecipeContract.Columns.IMAGE))
    val chef = getString(getColumnIndexOrThrow(RecipeContract.Columns.CHEF))
    val time = getString(getColumnIndexOrThrow(RecipeContract.Columns.TIME))
    val rating = getDouble(getColumnIndexOrThrow(RecipeContract.Columns.RATING))

    return Recipe(id, category, name, image, chef, time, rating)
}
