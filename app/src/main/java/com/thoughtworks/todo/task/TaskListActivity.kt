package com.thoughtworks.todo.task

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.thoughtworks.todo.R
import com.thoughtworks.todo.common.Constant.EXTRAS_TASK_ID
import com.thoughtworks.todo.data.entity.Task
import com.thoughtworks.todo.databinding.ActivityTaskListBinding
import dagger.hilt.android.AndroidEntryPoint
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@AndroidEntryPoint
class TaskListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTaskListBinding
    private val viewModel: TaskListViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTaskListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initView()
        initObserver()
        initListener()
    }

    private fun initView() {
        val date = Calendar.getInstance().time
        binding.dataWeekDay.text = SimpleDateFormat("EEEE, dd", Locale.ENGLISH).format(date)
        binding.dataMonth.text = SimpleDateFormat("MMM", Locale.ENGLISH).format(date)
    }

    private fun initListener() {
        binding.addTaskButton.setOnClickListener {
            val intent = Intent(this, TaskEditActivity::class.java)
            startActivity(intent)
        }
    }

    private fun initObserver() {
        val mAdapter = setTaskListAdapter()
        viewModel.taskList.observe(this) {
            mAdapter.updateTasks(it)
            binding.taskCount.text =
                String.format(getString(R.string.task_count), viewModel.taskList.value?.size ?: 0)
        }
    }

    private fun setTaskListAdapter(): TaskListAdapter {
        val taskListAdapter = TaskListAdapter(
            list = ArrayList(),
            callbacks = object : TaskListAdapter.ItemAdapterCallbacks {
                override fun onItemCheck(task: Task) {
                    Log.d("sisi", "setTaskListAdapter")
                    viewModel.checkTask(task)
                }

                override fun onItemClick(id: Long) {
                    val intent = Intent(this@TaskListActivity, TaskEditActivity::class.java)
                    intent.putExtra(EXTRAS_TASK_ID, id)
                    startActivity(intent)
                }
            })

        binding.taskList.apply {
            setHasFixedSize(true)
            layoutManager = LinearLayoutManager(context)
            adapter = taskListAdapter
        }
        return taskListAdapter
    }
}