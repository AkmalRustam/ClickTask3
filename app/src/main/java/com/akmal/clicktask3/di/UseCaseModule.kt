package com.akmal.clicktask3.di

import com.akmal.clicktask3.domain.usecase.AddTaskUseCase
import com.akmal.clicktask3.domain.usecase.DeleteTaskByIdUseCase
import com.akmal.clicktask3.domain.usecase.GetTasksUseCase
import com.akmal.clicktask3.domain.usecase.UpdateTaskByIdAndIsCompletedUseCase
import com.akmal.clicktask3.domain.usecase.impl.AddTaskUseCaseImpl
import com.akmal.clicktask3.domain.usecase.impl.DeleteTaskByIdUseCaseImpl
import com.akmal.clicktask3.domain.usecase.impl.GetTasksUseCaseImpl
import com.akmal.clicktask3.domain.usecase.impl.UpdateTaskByIdAndIsCompletedUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
interface UseCaseModule {

    @Binds
    fun bindGetTasksUseCase(impl: GetTasksUseCaseImpl): GetTasksUseCase

    @Binds
    fun bindAddTaskUseCase(impl: AddTaskUseCaseImpl): AddTaskUseCase

    @Binds
    fun bindDeleteTaskByIdUseCase(impl: DeleteTaskByIdUseCaseImpl): DeleteTaskByIdUseCase

    @Binds
    fun bindUpdateTaskByIdAndIsCompletedUseCase(impl: UpdateTaskByIdAndIsCompletedUseCaseImpl): UpdateTaskByIdAndIsCompletedUseCase
}