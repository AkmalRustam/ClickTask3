package com.akmal.clicktask3.domain.usecase.impl

import com.akmal.clicktask3.domain.repository.TaskRepository
import com.akmal.clicktask3.domain.usecase.UpdateTaskByIdAndIsCompletedUseCase
import javax.inject.Inject

class UpdateTaskByIdAndIsCompletedUseCaseImpl @Inject constructor(private val taskRepository: TaskRepository) :
    UpdateTaskByIdAndIsCompletedUseCase {
    override suspend fun invoke(id: Long, isCompleted: Boolean) {
        taskRepository.updateTaskByIdAndIsCompleted(id, isCompleted)
    }

}