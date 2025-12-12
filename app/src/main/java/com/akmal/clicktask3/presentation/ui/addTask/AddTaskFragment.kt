package com.akmal.clicktask3.presentation.ui.addTask

import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.akmal.clicktask3.databinding.FragmentAddTaskBinding
import com.akmal.clicktask3.presentation.base.BaseFragment
import com.akmal.clicktask3.presentation.ui.addTask.viewmodel.AddTaskViewModel
import com.akmal.clicktask3.util.extension.popBackStack
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AddTaskFragment : BaseFragment<FragmentAddTaskBinding>(FragmentAddTaskBinding::inflate) {

    private val viewModel: AddTaskViewModel by viewModels()

    override fun FragmentAddTaskBinding.setupListeners() {
        btnSave.setOnClickListener {
            val title = etTaskTitle.text.toString().trim()
            if (title.isNotEmpty()) {
                viewModel.addTask(title)
                popBackStack()
            }
        }
    }
}