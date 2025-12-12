package com.akmal.clicktask3.data.local.source

import com.akmal.clicktask3.data.local.db.entity.TaskEntity
import kotlinx.coroutines.flow.Flow

interface LocalDataSource {
    fun getTasks(): Flow<List<TaskEntity>>
    suspend fun deleteTaskById(id: Long)
    suspend fun updateTaskByIdAndIsCompleted(id: Long, isCompleted: Boolean)
    suspend fun addTask(task: TaskEntity)
}