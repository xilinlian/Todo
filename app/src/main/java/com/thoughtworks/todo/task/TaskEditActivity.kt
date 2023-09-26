package com.thoughtworks.todo.task

import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.ViewGroup
import android.widget.CalendarView
import android.widget.PopupWindow
import androidx.appcompat.app.AppCompatActivity
import com.thoughtworks.todo.databinding.ActivityTaskEditBinding
import com.thoughtworks.todo.utils.Utils
import java.util.Calendar

private const val OFFSET = 0

class TaskEditActivity : AppCompatActivity() {
    private val TAG = "sisi"
    private lateinit var binding: ActivityTaskEditBinding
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
            binding.deadline.text = Utils.dateFormat(deadline, "MMM d, YYYY")
            popupWindow.dismiss()
        }

        binding.saveButton.setOnClickListener {
        }
    }
}