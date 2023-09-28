package com.thoughtworks.todo.task

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.thoughtworks.todo.data.entity.Task
import com.thoughtworks.todo.databinding.TaskItemBinding

class TaskListAdapter(private var list: List<Task>, private val onItemCheckCallback: (task: Task) -> Unit) :
    RecyclerView.Adapter<TaskListAdapter.ItemViewHolder>() {

    class ItemViewHolder(val binding: TaskItemBinding) : ViewHolder(binding.root) {
        fun setDoneTextFlag(isDone: Boolean) {
            if (isDone) {
                binding.taskContent.paintFlags = Paint.STRIKE_THRU_TEXT_FLAG
            } else {
                binding.taskContent.paintFlags = Paint.STRIKE_THRU_TEXT_FLAG.inv() and
                        binding.taskContent.paintFlags
            }
        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = TaskItemBinding.inflate(inflater, parent, false)
        return ItemViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        val currentTask = list[position]
        holder.binding.model = currentTask
        holder.setDoneTextFlag(currentTask.done)

        val checkbox = holder.binding.checkbox
        checkbox.setOnClickListener {
            currentTask.done = checkbox.isChecked
            this.onItemCheckCallback(currentTask)
        }
    }

    fun updateTasks(tasks: List<Task>) {
        this.list = tasks
        this.notifyDataSetChanged()
    }
}


