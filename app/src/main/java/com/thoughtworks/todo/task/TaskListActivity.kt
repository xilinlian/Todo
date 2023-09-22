package com.thoughtworks.todo.task

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.thoughtworks.todo.R
import com.thoughtworks.todo.data.entity.Task
import com.thoughtworks.todo.databinding.ActivityTaskListBinding

class TaskListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityTaskListBinding.inflate(layoutInflater)
        val viewModel: TaskListViewModel by viewModels()
        val mAdapter = TaskListAdapter(list = ArrayList<Task>())
        setContentView(binding.root)
        binding.taskList.setHasFixedSize(true)
        binding.taskList.layoutManager = LinearLayoutManager(this)
        binding.taskList.adapter = mAdapter

        viewModel.getTaskList()
        viewModel.taskList.observe(this) {
            mAdapter.updateTasks(it)
            binding.taskCount.text = String.format(getString(R.string.task_count), viewModel.taskList.value?.size ?: 0)
        }
    }
}