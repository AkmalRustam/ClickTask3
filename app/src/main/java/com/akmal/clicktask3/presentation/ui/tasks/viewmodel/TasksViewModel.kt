package com.akmal.clicktask3.presentation.ui.tasks.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.akmal.clicktask3.domain.model.Task
import com.akmal.clicktask3.domain.usecase.DeleteTaskByIdUseCase
import com.akmal.clicktask3.domain.usecase.GetTasksUseCase
import com.akmal.clicktask3.domain.usecase.UpdateTaskByIdAndIsCompletedUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TasksViewModel @Inject constructor(
    private val getTasksUseCase: GetTasksUseCase,
    private val updateTaskByIdAndIsCompletedUseCase: UpdateTaskByIdAndIsCompletedUseCase,
    private val deleteTaskByIdUseCase: DeleteTaskByIdUseCase
) : ViewModel() {

    private val _tasksFlow = MutableStateFlow<List<Task>>(emptyList())
    val tasksFlow = _tasksFlow.asStateFlow()

    init {
        getTasks()
    }

    fun getTasks() {
        viewModelScope.launch {
            getTasksUseCase().collectLatest { tasks ->
                _tasksFlow.value = tasks
            }
        }
    }

    fun updateTaskByIdAndIsCompleted(id: Long, isCompleted: Boolean) {
        viewModelScope.launch {
            updateTaskByIdAndIsCompletedUseCase(id, isCompleted)
        }
    }

    fun deleteTaskById(id: Long) {
        viewModelScope.launch {
            deleteTaskByIdUseCase(id)
        }
    }
}