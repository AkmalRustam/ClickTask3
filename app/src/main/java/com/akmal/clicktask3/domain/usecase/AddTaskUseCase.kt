package com.akmal.clicktask3.domain.usecase

import com.akmal.clicktask3.domain.model.Task

interface AddTaskUseCase {
    suspend operator fun invoke(task: Task)
}