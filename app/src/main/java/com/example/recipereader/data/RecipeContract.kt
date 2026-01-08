package com.example.recipereader.data

import android.net.Uri

object RecipeContract {
    const val AUTHORITY = "com.survivalcoding.gangnam2kiandroidstudy.provider"
    val BASE_CONTENT_URI: Uri = Uri.parse("content://$AUTHORITY")
    const val PATH_RECIPES = "recipes"
    val CONTENT_URI: Uri = BASE_CONTENT_URI.buildUpon().appendPath(PATH_RECIPES).build()

    object Columns {
        const val ID = "id"
        const val CATEGORY = "category"
        const val NAME = "name"
        const val IMAGE = "image"
        const val CHEF = "chef"
        const val TIME = "time"
        const val RATING = "rating"
    }
}
