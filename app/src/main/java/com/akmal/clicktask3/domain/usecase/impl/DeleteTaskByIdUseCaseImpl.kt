package com.akmal.clicktask3.domain.usecase.impl

import com.akmal.clicktask3.domain.model.Task
import com.akmal.clicktask3.domain.repository.TaskRepository
import com.akmal.clicktask3.domain.usecase.AddTaskUseCase
import com.akmal.clicktask3.domain.usecase.DeleteTaskByIdUseCase
import javax.inject.Inject

class DeleteTaskByIdUseCaseImpl @Inject constructor(private val taskRepository: TaskRepository) :
    DeleteTaskByIdUseCase {
    override suspend fun invoke(id: Long) {
        taskRepository.deleteTaskById(id)
    }
}