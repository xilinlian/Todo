package com.thoughtworks.todo.task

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
import com.thoughtworks.todo.data.entity.Task
import com.thoughtworks.todo.databinding.ActivityTaskEditBinding
import com.thoughtworks.todo.utils.Utils
import dagger.hilt.android.AndroidEntryPoint
import java.util.Calendar

private const val OFFSET = 0

private const val MMM_D_YYYY = "MMM d, yyyy"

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

        initCalendarView()

        initListener()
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

        binding.saveButton.setOnClickListener {
            val deadlineText = binding.deadline.text.toString()
            val titleText = binding.title.text.toString()

            if (deadlineText == "" || titleText == "") {
                showToast("Title and deadline can not be empty")
                return@setOnClickListener
            }

            val calendar = Calendar.getInstance()
            calendar.time = Utils.parseStringToDate(MMM_D_YYYY, deadlineText)
            val descriptionText = binding.description.text.toString()
            val isDone = binding.doneCheckbox.isChecked
            viewModel.saveTask(Task(title = titleText, deadline = calendar, description = descriptionText, done = isDone))

            showToast("create task successfully")

            val intent = Intent(this, TaskListActivity::class.java)
            startActivity(intent)
            finish()

        }
    }

    private fun showToast(s: String) {
        Toast.makeText(this, s, Toast.LENGTH_LONG).show()
    }
}