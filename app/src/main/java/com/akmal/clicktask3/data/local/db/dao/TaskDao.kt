package com.akmal.clicktask3.data.local.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.REPLACE
import androidx.room.Query
import com.akmal.clicktask3.data.local.db.entity.TaskEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {

    @Query("SELECT * FROM tasks")
    fun getTasks(): Flow<List<TaskEntity>>

    @Query("DELETE FROM tasks WHERE id = :id")
    suspend fun deleteTaskById(id: Long)

    @Query("UPDATE tasks SET is_completed = :isCompleted WHERE id = :id")
    suspend fun updateTaskByIdAndIsCompleted(id: Long, isCompleted: Boolean)

    @Insert(onConflict = REPLACE)
    suspend fun addTask(task: TaskEntity)

}