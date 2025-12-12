package com.akmal.clicktask3.presentation.ui.addTask.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.akmal.clicktask3.data.local.constant.LocalConstant
import com.akmal.clicktask3.data.local.constant.LocalConstant.TASK_ENTITY_IS_COMPLETED_DEFAULT_VALUE
import com.akmal.clicktask3.domain.model.Task
import com.akmal.clicktask3.domain.usecase.AddTaskUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddTaskViewModel @Inject constructor(
    private val addTaskUseCase: AddTaskUseCase
) : ViewModel() {

    fun addTask(taskTitle: String) {
        viewModelScope.launch {
            val task = Task(
                id = LocalConstant.TASK_ENTITY_DEFAULT_ID,
                title = taskTitle,
                isCompleted = TASK_ENTITY_IS_COMPLETED_DEFAULT_VALUE
            )
            addTaskUseCase(task)
        }
    }
}