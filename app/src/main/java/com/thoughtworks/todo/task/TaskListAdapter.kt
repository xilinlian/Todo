package com.thoughtworks.todo.task

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.thoughtworks.todo.data.entity.Task
import com.thoughtworks.todo.databinding.TaskItemBinding

class TaskListAdapter(private var list: List<Task>) :
    RecyclerView.Adapter<TaskListAdapter.ListViewHolder>() {

    class ListViewHolder(val binding: TaskItemBinding) : ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = TaskItemBinding.inflate(inflater, parent, false)
        return ListViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        holder.binding.model = list[position]
    }

    fun updateTasks(tasks: List<Task>) {
        this.list = tasks
    }
}


