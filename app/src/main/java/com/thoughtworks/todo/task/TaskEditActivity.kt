package com.thoughtworks.todo.task

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.ViewGroup
import android.widget.CalendarView
import android.widget.PopupWindow
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.thoughtworks.todo.common.Constant.EXTRAS_TASK_ID
import com.thoughtworks.todo.common.Constant.EXTRAS_TASK_TITLE
import com.thoughtworks.todo.common.Constant.MMM_D_YYYY
import com.thoughtworks.todo.data.entity.Task
import com.thoughtworks.todo.databinding.ActivityTaskEditBinding
import com.thoughtworks.todo.receiver.AlarmReceiver
import com.thoughtworks.todo.utils.Utils
import dagger.hilt.android.AndroidEntryPoint
import java.util.Calendar

private const val OFFSET = 0

private const val SIX_HOUR = 6 * 60 * 1000

@AndroidEntryPoint
class TaskEditActivity : AppCompatActivity() {
    private val TAG = "sisi"
    private lateinit var binding: ActivityTaskEditBinding
    private val viewModel: TaskEditViewModel by viewModels()
    private lateinit var calendarView: CalendarView
    private lateinit var popupWindow: PopupWindow
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTaskEditBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initView()

        initListener()

        initObserver()
    }

    private fun initView() {
        val taskId = intent.getLongExtra(EXTRAS_TASK_ID, 0)
        viewModel.findById(taskId)
        viewModel.initializedTask.observe(this) {
            binding.task = viewModel.initializedTask.value
            setDeadlineView()
        }

        initCalendarView()
    }

    private fun setDeadlineView() {
        binding.deadline.text = Utils.dateFormat(
            viewModel.initializedTask.value?.deadline ?: Calendar.getInstance(),
            MMM_D_YYYY
        )
    }

    private fun initObserver() {
        viewModel.savedTask.observe(this) {
            val alarmManager = getSystemService(ALARM_SERVICE) as AlarmManager
            val intent = Intent(this, AlarmReceiver::class.java)
            val task = viewModel.savedTask.value!!
            intent.putExtra(EXTRAS_TASK_ID, task.id)
            intent.putExtra(EXTRAS_TASK_TITLE, task.title)

            val pendingIntent = PendingIntent.getBroadcast(
                this, task.id.toInt(), intent,
                PendingIntent.FLAG_ONE_SHOT or PendingIntent.FLAG_IMMUTABLE
            )

            if (task.reminder && !task.done) {
                val triggerAtMillis = task.deadline.timeInMillis + SIX_HOUR
                alarmManager.set(AlarmManager.RTC_WAKEUP, triggerAtMillis, pendingIntent)
            } else {
                pendingIntent.cancel()
                alarmManager.cancel(pendingIntent)
            }
        }
    }

    private fun initCalendarView() {
        calendarView = CalendarView(this)
        calendarView.minDate = Calendar.getInstance().timeInMillis
        popupWindow = PopupWindow(
            calendarView,
            ViewGroup.LayoutParams.WRAP_CONTENT,
            ViewGroup.LayoutParams.WRAP_CONTENT,
            true
        )
        popupWindow.setBackgroundDrawable(ColorDrawable(Color.WHITE))
        popupWindow.isOutsideTouchable = true
    }

    private fun initListener() {
        binding.deadline.setOnClickListener {
            Log.d(TAG, "initListener: click deadline")
            popupWindow.showAsDropDown(it, OFFSET, OFFSET)
        }

        calendarView.setOnDateChangeListener { _, year, month, dayOfMonth ->
            val deadline = Calendar.getInstance()
            deadline.set(year, month, dayOfMonth)
            binding.deadline.text = Utils.dateFormat(deadline, MMM_D_YYYY)
            popupWindow.dismiss()
        }

        binding.doneCheckbox.setOnClickListener {
            viewModel.checkTask(binding.doneCheckbox.isChecked)
        }

        binding.saveButton.setOnClickListener {
            val deadlineText = binding.deadline.text.toString()
            val titleText = binding.title.text.toString()

            if (deadlineText == "" || titleText == "") {
                showToast("Title and deadline can not be empty")
                return@setOnClickListener
            }

            saveTask(deadlineText, titleText)

            if (viewModel.initializedTask.value == null) {
                showToast("create task successfully")
            } else {
                showToast("update task successfully")
            }

            returnToListActivity()
        }

        binding.deleteButton.setOnClickListener {
            binding.task?.let { it1 ->
                viewModel.deleteTask(it1)
                showToast("delete task successfully")
            }
            returnToListActivity()
        }

        binding.toolbar.setOnClickListener {
            startActivity(Intent(this, TaskListActivity::class.java))
            finish()
        }
    }

    private fun returnToListActivity() {
        val intent = Intent(this, TaskListActivity::class.java)
        startActivity(intent)
        finish()
    }

    private fun saveTask(deadlineText: String, titleText: String) {
        val calendar = Calendar.getInstance()
        calendar.time = Utils.parseStringToDate(MMM_D_YYYY, deadlineText)
        val descriptionText = binding.description.text.toString()
        val isDone = binding.doneCheckbox.isChecked
        val isRemind = binding.reminder.isChecked
        viewModel.saveTaskWithReminder(
            Task(
                id = binding.task?.id ?: 0,
                title = titleText,
                deadline = calendar,
                description = descriptionText,
                done = isDone,
                reminder = isRemind
            )
        )
    }

    private fun showToast(s: String) {
        Toast.makeText(this, s, Toast.LENGTH_LONG).show()
    }
}