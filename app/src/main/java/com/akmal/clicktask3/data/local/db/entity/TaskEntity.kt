package com.akmal.clicktask3.data.local.db.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.akmal.clicktask3.data.local.constant.LocalConstant.TASKS_TABLE_NAME
import com.akmal.clicktask3.data.local.constant.LocalConstant.TASK_ENTITY_DEFAULT_ID
import com.akmal.clicktask3.data.local.constant.LocalConstant.TASK_ENTITY_IS_COMPLETED_DEFAULT_VALUE

@Entity(tableName = TASKS_TABLE_NAME)
data class TaskEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = TASK_ENTITY_DEFAULT_ID,
    val title: String,
    @ColumnInfo(name = "is_completed") val isCompleted: Boolean = TASK_ENTITY_IS_COMPLETED_DEFAULT_VALUE
)
