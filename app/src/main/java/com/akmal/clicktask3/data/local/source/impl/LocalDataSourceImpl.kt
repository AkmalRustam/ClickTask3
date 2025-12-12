package com.akmal.clicktask3.data.local.source.impl

import com.akmal.clicktask3.data.local.db.dao.TaskDao
import com.akmal.clicktask3.data.local.db.entity.TaskEntity
import com.akmal.clicktask3.data.local.source.LocalDataSource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LocalDataSourceImpl @Inject constructor(
    private val taskDao: TaskDao
) : LocalDataSource {
    override fun getTasks(): Flow<List<TaskEntity>> {
        return taskDao.getTasks()
    }

    override suspend fun deleteTaskById(id: Long) {
        return taskDao.deleteTaskById(id)
    }

    override suspend fun updateTaskByIdAndIsCompleted(
        id: Long,
        isCompleted: Boolean
    ) {
        return taskDao.updateTaskByIdAndIsCompleted(id, isCompleted)
    }

    override suspend fun addTask(task: TaskEntity) {
        return taskDao.addTask(task)
    }
}