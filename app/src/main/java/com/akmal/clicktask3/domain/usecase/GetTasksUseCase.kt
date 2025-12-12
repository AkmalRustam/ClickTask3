package com.akmal.clicktask3.domain.usecase

import com.akmal.clicktask3.domain.model.Task
import kotlinx.coroutines.flow.Flow

interface GetTasksUseCase {
    operator fun invoke(): Flow<List<Task>>
}