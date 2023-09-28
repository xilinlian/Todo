package com.thoughtworks.todo.task

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.thoughtworks.todo.R
import com.thoughtworks.todo.data.entity.Task
import com.thoughtworks.todo.databinding.TaskItemBinding

class TaskListAdapter(
    private var list: List<Task>,
    private val callbacks: ItemAdapterCallbacks
) :
    RecyclerView.Adapter<TaskListAdapter.ItemViewHolder>() {

    interface ItemAdapterCallbacks {
        fun onItemCheck(task: Task)
        fun onItemClick(id: Long)
    }

    class ItemViewHolder(val binding: TaskItemBinding) : ViewHolder(binding.root) {
        fun setDoneTextFlag(isDone: Boolean) {
            if (isDone) {
                binding.taskTitle.paintFlags = Paint.STRIKE_THRU_TEXT_FLAG
                binding.taskTitle.setTextColor(ContextCompat.getColor(binding.taskTitle.context, R.color.gray))
            } else {
                binding.taskTitle.paintFlags = Paint.STRIKE_THRU_TEXT_FLAG.inv() and
                        binding.taskTitle.paintFlags
                binding.taskTitle.setTextColor(ContextCompat.getColor(binding.taskTitle.context, R.color.black))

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
            this.callbacks.onItemCheck(currentTask)
        }
        holder.binding.taskTitle.setOnClickListener {
            this.callbacks.onItemClick(currentTask.id)
        }
    }

    fun updateTasks(tasks: List<Task>) {
        this.list = tasks
        this.notifyDataSetChanged()
    }
}


