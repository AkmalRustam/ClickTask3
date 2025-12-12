package com.akmal.clicktask3.domain.repository

import com.akmal.clicktask3.domain.model.Task
import kotlinx.coroutines.flow.Flow

interface TaskRepository {
    fun getTasks(): Flow<List<Task>>
    suspend fun deleteTaskById(id: Long)
    suspend fun updateTaskByIdAndIsCompleted(id: Long, isCompleted: Boolean)
    suspend fun addTask(task: Task)
}