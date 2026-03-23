package com.example.week10

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader

object JSONUtility {

    fun loadMovies(context: Context): List<Movie> {
        val movieList = mutableListOf<Movie>()

        try {
            val inputStream = context.assets.open("movies.json")
            val reader = BufferedReader(InputStreamReader(inputStream))
            val jsonString = reader.use { it.readText() }

            val jsonArray = JSONArray(jsonString)

            for (i in 0 until jsonArray.length()) {
                try {
                    val obj = jsonArray.getJSONObject(i)

                    val title = parseTitle(obj)
                    val year = parseYear(obj.opt("year"))
                    val genre = parseGenre(obj)
                    val posterResId = parsePoster(context, obj)

                    movieList.add(Movie(title, year, genre, posterResId))

                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }

        } catch (e: Exception) {
            e.printStackTrace()
        }

        return movieList
    }

    private fun parseTitle(obj: JSONObject): String {
        val raw = obj.opt("title")
        return if (raw == null || raw == JSONObject.NULL) {
            "Unknown Title"
        } else raw.toString()
    }

    private fun parseGenre(obj: JSONObject): String {
        val raw = obj.opt("genre")
        return if (raw == null || raw == JSONObject.NULL) {
            "Unknown Genre"
        } else raw.toString()
    }

    private fun parseYear(yearObj: Any?): Int {
        return try {
            when (yearObj) {
                is Int -> if (yearObj > 0) yearObj else 0
                is Double -> if (yearObj % 1 == 0.0) yearObj.toInt() else 0
                is String -> yearObj.toIntOrNull() ?: 0
                else -> 0
            }
        } catch (e: Exception) {
            0
        }
    }

    private fun parsePoster(context: Context, obj: JSONObject): Int {
        val name = obj.optString("poster", null)
        if (name == null || name == "null") return R.drawable.placeholder

        val resId = context.resources.getIdentifier(
            name,
            "drawable",
            context.packageName
        )

        return if (resId != 0) resId else R.drawable.placeholder
    }
}