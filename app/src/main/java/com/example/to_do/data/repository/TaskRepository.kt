package com.example.to_do.data.repository

import android.content.Context
import com.example.to_do.data.model.Task
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

class TaskRepository private constructor(private val context: Context) {
    private val tasks = MutableStateFlow<List<Task>>(emptyList())

    companion object {
        private const val FILE_NAME = "tasks.json"
        @Volatile
        private var INSTANCE: TaskRepository? = null

        fun getInstance(context: Context): TaskRepository =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: TaskRepository(context.applicationContext).also { INSTANCE = it }
            }
    }

    init {
        // load from disk
        val loaded = readFromFile()
        tasks.value = loaded
    }

    fun observeAll(): Flow<List<Task>> = tasks.asStateFlow()

    suspend fun getById(id: Long): Task? = withContext(Dispatchers.IO) { tasks.value.firstOrNull { it.id == id } }

    suspend fun insert(task: Task): Long = withContext(Dispatchers.IO) {
        val newId = (tasks.value.maxOfOrNull { it.id } ?: 0L) + 1L
        val now = System.currentTimeMillis()
        val t = task.copy(id = newId, createdAt = now, updatedAt = now)
        val updated = tasks.value + t
        tasks.value = updated
        writeToFile(updated)
        newId
    }

    suspend fun update(task: Task) = withContext(Dispatchers.IO) {
        val updated = tasks.value.map { if (it.id == task.id) task.copy(updatedAt = System.currentTimeMillis()) else it }
        tasks.value = updated
        writeToFile(updated)
    }

    suspend fun delete(task: Task) = withContext(Dispatchers.IO) {
        val updated = tasks.value.filterNot { it.id == task.id }
        tasks.value = updated
        writeToFile(updated)
    }

    suspend fun clearCompleted() = withContext(Dispatchers.IO) {
        val updated = tasks.value.filterNot { it.isCompleted }
        tasks.value = updated
        writeToFile(updated)
    }

    private fun readFromFile(): List<Task> {
        return try {
            val file = File(context.filesDir, FILE_NAME)
            if (!file.exists()) return emptyList()
            val text = file.readText()
            if (text.isBlank()) return emptyList()
            val arr = JSONArray(text)
            val list = mutableListOf<Task>()
            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                list.add(jsonToTask(obj))
            }
            list
        } catch (e: Exception) {
            emptyList()
        }
    }

    private fun writeToFile(list: List<Task>) {
        try {
            val arr = JSONArray()
            list.forEach { arr.put(taskToJson(it)) }
            val file = File(context.filesDir, FILE_NAME)
            file.writeText(arr.toString())
        } catch (_: Exception) { }
    }

    private fun taskToJson(task: Task): JSONObject {
        val obj = JSONObject()
        obj.put("id", task.id)
        obj.put("title", task.title)
        obj.put("description", task.description)
        obj.put("createdAt", task.createdAt)
        obj.put("updatedAt", task.updatedAt)
        obj.put("dueAt", task.dueAt)
        obj.put("isCompleted", task.isCompleted)
        obj.put("priority", task.priority)
        obj.put("order", task.order)
        return obj
    }

    private fun jsonToTask(obj: JSONObject): Task = Task(
        id = obj.optLong("id", 0L),
        title = obj.optString("title", ""),
        description = obj.optString("description", null),
        createdAt = obj.optLong("createdAt", System.currentTimeMillis()),
        updatedAt = obj.optLong("updatedAt", System.currentTimeMillis()),
        dueAt = if (obj.has("dueAt")) obj.optLong("dueAt") else null,
        isCompleted = obj.optBoolean("isCompleted", false),
        priority = obj.optInt("priority", 0),
        order = if (obj.has("order")) obj.optInt("order") else null
    )
}
