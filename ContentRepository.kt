package com.mushiraw.yemetal.data

import android.content.Context
import com.mushiraw.yemetal.model.AppData
import kotlinx.serialization.json.Json

class ContentRepository(private val context: Context) {
    private val jsonParser = Json { ignoreUnknownKeys = true }

    fun loadAppContent(): AppData {
        val jsonString = context.assets
            .open("mushiraw_yemetal_content_2.json")
            .bufferedReader()
            .use { it.readText() }
        return jsonParser.decodeFromString(jsonString)
    }
}
