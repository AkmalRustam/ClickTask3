package com.akmal.clicktask3.presentation.ui.tasks

import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import com.akmal.clicktask3.R
import com.akmal.clicktask3.databinding.FragmentTasksBinding
import com.akmal.clicktask3.domain.model.Task
import com.akmal.clicktask3.presentation.base.BaseFragment
import com.akmal.clicktask3.presentation.ui.tasks.adapter.TasksAdapter
import com.akmal.clicktask3.presentation.ui.tasks.viewmodel.TasksViewModel
import com.akmal.clicktask3.util.extension.invisible
import com.akmal.clicktask3.util.extension.navigateTo
import com.akmal.clicktask3.util.extension.visible
import com.akmal.clicktask3.util.helper.RecyclerViewItemTouchHelperCallback
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class TasksFragment : BaseFragment<FragmentTasksBinding>(FragmentTasksBinding::inflate) {

    private val viewModel: TasksViewModel by viewModels()
    private val tasksAdapter: TasksAdapter by lazy {
        TasksAdapter(this::taskClick)
    }

    override fun FragmentTasksBinding.setupViews() {
        setupRecyclerView()
    }

    override fun FragmentTasksBinding.setupListeners() {
        fabAdd.setOnClickListener {
            navigateTo(R.id.action_tasksFragment_to_addTaskFragment)
        }
    }

    override fun FragmentTasksBinding.setupObservables() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.tasksFlow.collectLatest { tasks ->
                    updateTaskAvailableTextByTasks(tasks)
                    tasksAdapter.submitList(tasks)
                }
            }
        }
    }

    private fun updateTaskAvailableTextByTasks(tasks: List<Task>) {
        if (tasks.isEmpty()) binding.tvTaskAvailable.visible()
        else binding.tvTaskAvailable.invisible()
    }

    private fun FragmentTasksBinding.setupRecyclerView() {
        val recyclerViewTasksLayoutManager = LinearLayoutManager(requireContext())
        recyclerViewTasks.apply {
            layoutManager = recyclerViewTasksLayoutManager
            adapter = tasksAdapter
        }
        ItemTouchHelper(
            RecyclerViewItemTouchHelperCallback { itemPosition ->
                val task = tasksAdapter.currentList[itemPosition]
                viewModel.deleteTaskById(task.id)
            }
        ).attachToRecyclerView(recyclerViewTasks)
    }

    private fun taskClick(task: Task, isChecked: Boolean) {
        viewModel.updateTaskByIdAndIsCompleted(task.id, isChecked)
    }
}
