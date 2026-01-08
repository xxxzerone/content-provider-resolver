package com.example.recipereader.data.source

import android.content.ContentResolver
import android.database.Cursor
import android.util.Log
import com.example.recipereader.data.RecipeContract

class RecipeDataSource(private val contentResolver: ContentResolver) {
    private val TAG = "RecipeDataSource"

    fun getRecipesCursor(): Cursor? {
        Log.d(TAG, "Querying ContentProvider at: ${RecipeContract.CONTENT_URI}")
        val cursor = contentResolver.query(
            RecipeContract.CONTENT_URI,
            null,
            null,
            null,
            null
        )
        if (cursor == null) {
            Log.e(TAG, "Query returned null cursor. Provider might not be installed or authority is wrong.")
        } else {
            Log.d(TAG, "Query successful. Cursor count: ${cursor.count}")
        }
        return cursor
    }
}
