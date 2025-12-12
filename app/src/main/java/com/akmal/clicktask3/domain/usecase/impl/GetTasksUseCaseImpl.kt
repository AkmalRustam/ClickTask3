package com.akmal.clicktask3.domain.usecase.impl

import com.akmal.clicktask3.domain.model.Task
import com.akmal.clicktask3.domain.repository.TaskRepository
import com.akmal.clicktask3.domain.usecase.GetTasksUseCase
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTasksUseCaseImpl @Inject constructor(private val taskRepository: TaskRepository) :
    GetTasksUseCase {
    override fun invoke(): Flow<List<Task>> {
        return taskRepository.getTasks()
    }
}