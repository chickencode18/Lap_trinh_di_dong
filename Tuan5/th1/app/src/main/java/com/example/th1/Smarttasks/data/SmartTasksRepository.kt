// app/src/main/java/com/example/th1/smarttasks/data/SmartTasksRepository.kt
package com.example.th1.smarttasks.data

import com.example.th1.smarttasks.network.ApiFactory
import com.google.gson.Gson
import com.google.gson.JsonArray
import com.google.gson.JsonElement
import com.google.gson.JsonObject
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class SmartTasksRepository {
    private val api = ApiFactory.api
    private val gson = Gson()
    private val listType = object : TypeToken<List<Task>>() {}.type

    suspend fun fetchTasks(): Result<List<Task>> = withContext(Dispatchers.IO) {
        runCatching {
            val res = api.getTasksRaw()
            if (!res.isSuccessful) error("HTTP ${res.code()}")

            val el = res.body()
            parseTasksFlexible(el)
        }
    }

    suspend fun fetchTask(id: String): Result<Task> = withContext(Dispatchers.IO) {
        runCatching {
            val res = api.getTaskRaw(id)
            if (!res.isSuccessful) error("HTTP ${res.code()}")

            val el = res.body() ?: error("Empty body")
            parseTaskFlexible(el)
        }
    }

    suspend fun deleteTask(id: String): Result<Unit> = withContext(Dispatchers.IO) {
        runCatching {
            val res = api.deleteTask(id)
            if (res.isSuccessful) Unit else error("HTTP ${res.code()}")
        }
    }

    // ------- helpers -------
    private fun parseTasksFlexible(el: JsonElement?): List<Task> {
        if (el == null) return emptyList()

        // Case 1: là mảng ngay
        if (el.isJsonArray) {
            return gson.fromJson(el, listType)
        }

        // Case 2: là object -> tìm trường chứa mảng
        if (el.isJsonObject) {
            val obj = el.asJsonObject
            val arrCandidate = findArray(obj, "data", "tasks", "items", "list")
            if (arrCandidate != null) {
                return gson.fromJson(arrCandidate, listType)
            }
            // Không có mảng -> có thể là một task đơn
            val single = gson.fromJson(obj, Task::class.java)
            return listOf(single)
        }

        return emptyList()
    }

    private fun parseTaskFlexible(el: JsonElement): Task {
        // Nếu bọc trong { data: {...} } hoặc { task: {...} }
        if (el.isJsonObject) {
            val obj = el.asJsonObject
            val inner = findObject(obj, "data", "task", "item")
            if (inner != null) {
                return gson.fromJson(inner, Task::class.java)
            }
        }
        // Mặc định: parse thẳng
        return gson.fromJson(el, Task::class.java)
    }

    private fun findArray(obj: JsonObject, vararg keys: String): JsonArray? {
        for (k in keys) {
            if (obj.has(k) && obj[k].isJsonArray) return obj[k].asJsonArray
        }
        return null
    }

    private fun findObject(obj: JsonObject, vararg keys: String): JsonObject? {
        for (k in keys) {
            if (obj.has(k) && obj[k].isJsonObject) return obj[k].asJsonObject
        }
        return null
    }
}
