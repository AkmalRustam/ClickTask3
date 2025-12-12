package com.akmal.clicktask3.presentation.ui.tasks.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import com.akmal.clicktask3.databinding.RecyclerViewTasksItemBinding
import com.akmal.clicktask3.domain.model.Task
import com.akmal.clicktask3.presentation.base.BaseAdapter

class TasksAdapter(
    private val onTaskChecked: (Task, Boolean) -> Unit
) : BaseAdapter<Task, RecyclerViewTasksItemBinding>(TaskDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val binding = RecyclerViewTasksItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TaskViewHolder(binding)
    }

    inner class TaskViewHolder(binding: RecyclerViewTasksItemBinding) :
        BaseViewHolder<Task, RecyclerViewTasksItemBinding>(binding) {
        override fun RecyclerViewTasksItemBinding.setupViews(item: Task) {
            tvTitle.text = item.title
            cbCompleted.setOnCheckedChangeListener(null)
            cbCompleted.isChecked = item.isCompleted
        }

        override fun RecyclerViewTasksItemBinding.setupValues(item: Task) {
        }

        override fun RecyclerViewTasksItemBinding.setupListeners(item: Task) {
            cbCompleted.setOnCheckedChangeListener { _, isChecked ->
                onTaskChecked(item, isChecked)
            }
        }
    }

    class TaskDiffCallback : DiffUtil.ItemCallback<Task>() {
        override fun areItemsTheSame(oldItem: Task, newItem: Task): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Task, newItem: Task): Boolean {
            return oldItem == newItem
        }
    }
}