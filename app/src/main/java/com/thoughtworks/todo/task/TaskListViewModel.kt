package com.thoughtworks.todo.task

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.thoughtworks.todo.data.entity.Task
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class TaskListViewModel: ViewModel() {
    private val _taskList = MutableLiveData<List<Task>>()

    val taskList: LiveData<List<Task>>
        get() = _taskList

    private val date: String =
        SimpleDateFormat("MMM d", Locale.ENGLISH).format(Calendar.getInstance().time)
    fun getTaskList() {
        _taskList.value = listOf<Task>(
            Task(content = "task 1", date = date),
            Task(content = "task 2", date = date),
            Task(content = "task 3", date = date),
            Task(content = "task 4", date = date),
            Task(content = "task 5", date = date))
    }


}