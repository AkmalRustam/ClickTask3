package com.akmal.clicktask3.data.repository

import com.akmal.clicktask3.data.local.mapper.toDomain
import com.akmal.clicktask3.data.local.mapper.toEntity
import com.akmal.clicktask3.data.local.source.LocalDataSource
import com.akmal.clicktask3.domain.model.Task
import com.akmal.clicktask3.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TaskRepositoryImpl @Inject constructor(
    private val localDataSource: LocalDataSource,
) : TaskRepository {
    override fun getTasks(): Flow<List<Task>> {
        val tasks = localDataSource.getTasks().map { tasks ->
            tasks.map { task ->
                task.toDomain()
            }
        }
        return tasks
    }

    override suspend fun deleteTaskById(id: Long) {
        localDataSource.deleteTaskById(id)
    }

    override suspend fun updateTaskByIdAndIsCompleted(
        id: Long,
        isCompleted: Boolean
    ) {
        localDataSource.updateTaskByIdAndIsCompleted(id, isCompleted)
    }

    override suspend fun addTask(task: Task) {
        localDataSource.addTask(task.toEntity())

    }
}