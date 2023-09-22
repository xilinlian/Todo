package com.thoughtworks.todo.task

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.thoughtworks.todo.R
import com.thoughtworks.todo.data.entity.Task
import com.thoughtworks.todo.utils.Utils

class TaskListAdapter(private var list: List<Task>) :
    RecyclerView.Adapter<TaskListAdapter.ListViewHolder>() {

    class ListViewHolder(view: View) : ViewHolder(view) {
        val content: TextView = view.findViewById(R.id.task_content)
        val date: TextView = view.findViewById(R.id.task_date)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.task_item, parent, false)

        return ListViewHolder(view)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        holder.content.text = list[position].content
        holder.date.text = Utils().deadlineFormat(list[position].deadline)
    }



    fun updateTasks(tasks: List<Task>) {
        this.list = tasks
    }
}


