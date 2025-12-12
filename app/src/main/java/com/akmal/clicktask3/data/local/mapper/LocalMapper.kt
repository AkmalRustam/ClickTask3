package com.akmal.clicktask3.data.local.mapper

import com.akmal.clicktask3.data.local.db.entity.TaskEntity
import com.akmal.clicktask3.domain.model.Task

fun TaskEntity.toDomain(): Task = Task(
    this.id,
    this.title,
    this.isCompleted
)

fun Task.toEntity(): TaskEntity = TaskEntity(
    this.id,
    this.title,
    this.isCompleted
)