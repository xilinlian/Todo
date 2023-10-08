package com.thoughtworks.todo.task

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.thoughtworks.todo.R
import com.thoughtworks.todo.common.Constant.EXTRAS_TASK_ID
import com.thoughtworks.todo.data.entity.Task
import com.thoughtworks.todo.databinding.ActivityTaskListBinding
import com.thoughtworks.todo.login.LoginActivity
import com.thoughtworks.todo.login.LoginStatus
import com.thoughtworks.todo.repository.UserRepository
import com.thoughtworks.todo.utils.UserContext
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import javax.inject.Inject

@AndroidEntryPoint
class TaskListActivity : AppCompatActivity() {

    @Inject lateinit var userRepository: UserRepository

    private lateinit var binding: ActivityTaskListBinding
    private val viewModel: TaskListViewModel by viewModels()
    private lateinit var mAdapter: TaskListAdapter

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

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)
    }

    private fun initListener() {
        binding.addTaskButton.setOnClickListener {
            val intent = Intent(this, TaskEditActivity::class.java)
            startActivity(intent)
        }
    }

    private fun initObserver() {
        setTaskListAdapter()
        viewModel.taskList.observe(this) {
            mAdapter.updateTasks(it)
            binding.taskCount.text =
                String.format(getString(R.string.task_count), viewModel.taskList.value?.size ?: 0)
        }
    }

    private fun setTaskListAdapter() {
        mAdapter = TaskListAdapter(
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
            adapter = mAdapter
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_home, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.log_out -> {
                lifecycleScope.launch {
                    userRepository.updateLoginUserStatus(
                        UserContext.getUser()!!,
                        LoginStatus.LOGGED_OUT
                    )
                }
                goToLoginActivity()
                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun goToLoginActivity() {
        Intent(this, LoginActivity::class.java).also {
            startActivity(it)
        }
        finish()
    }
}