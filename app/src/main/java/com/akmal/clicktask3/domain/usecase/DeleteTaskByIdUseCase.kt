package com.akmal.clicktask3.domain.usecase

interface DeleteTaskByIdUseCase {
    suspend operator fun invoke(id: Long)
}