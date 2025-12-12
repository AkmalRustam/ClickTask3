package com.akmal.clicktask3.domain.usecase.impl

import com.akmal.clicktask3.domain.model.Task
import com.akmal.clicktask3.domain.repository.TaskRepository
import com.akmal.clicktask3.domain.usecase.AddTaskUseCase
import javax.inject.Inject

class AddTaskUseCaseImpl @Inject constructor(private val taskRepository: TaskRepository) :
    AddTaskUseCase {
    override suspend fun invoke(task: Task) {
        taskRepository.addTask(task)

    }
}