package com.akmal.clicktask3.domain.usecase

interface UpdateTaskByIdAndIsCompletedUseCase {
    suspend operator fun invoke(id: Long, isCompleted: Boolean)
}