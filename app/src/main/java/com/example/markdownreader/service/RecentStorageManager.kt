package com.anumhosen.markdownreader.service

import android.content.Context
import android.content.Intent
import android.net.Uri
import org.json.JSONArray
import org.json.JSONObject

data class RecentItem(
    val name: String,
    val uriString: String,
    val isDirectory: Boolean,
    val timestamp: Long = System.currentTimeMillis()
) {
    fun toUri(): Uri = Uri.parse(uriString)
}

object RecentStorageManager {
    private const val PREFS_NAME = "markdown_reader_recents"
    private const val KEY_RECENTS = "recent_items_json"
    private const val MAX_RECENTS = 10

    fun addRecentItem(context: Context, name: String, uri: Uri, isDirectory: Boolean) {
        // Take persistable permission if possible
        try {
            val takeFlags = Intent.FLAG_GRANT_READ_URI_PERMISSION
            context.contentResolver.takePersistableUriPermission(uri, takeFlags)
        } catch (e: Exception) {
            // Non-persistable Uris ignore gracefully
        }

        val currentList = getRecentItems(context).toMutableList()
        currentList.removeAll { it.uriString == uri.toString() }

        currentList.add(0, RecentItem(name, uri.toString(), isDirectory))

        if (currentList.size > MAX_RECENTS) {
            currentList.subList(MAX_RECENTS, currentList.size).clear()
        }

        saveList(context, currentList)
    }

    fun getRecentItems(context: Context): List<RecentItem> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val jsonString = prefs.getString(KEY_RECENTS, null) ?: return emptyList()
        val list = mutableListOf<RecentItem>()
        try {
            val jsonArray = JSONArray(jsonString)
            for (i in 0 until jsonArray.length()) {
                val obj = jsonArray.getJSONObject(i)
                list.add(
                    RecentItem(
                        name = obj.getString("name"),
                        uriString = obj.getString("uriString"),
                        isDirectory = obj.getBoolean("isDirectory"),
                        timestamp = obj.optLong("timestamp", System.currentTimeMillis())
                    )
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return list
    }

    private fun saveList(context: Context, list: List<RecentItem>) {
        val jsonArray = JSONArray()
        for (item in list) {
            val obj = JSONObject().apply {
                put("name", item.name)
                put("uriString", item.uriString)
                put("isDirectory", item.isDirectory)
                put("timestamp", item.timestamp)
            }
            jsonArray.put(obj)
        }
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_RECENTS, jsonArray.toString()).apply()
    }
}
