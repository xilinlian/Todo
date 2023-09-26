package com.thoughtworks.todo.task

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.thoughtworks.todo.data.entity.Task
import java.util.Calendar

class TaskListViewModel : ViewModel() {
    private val _taskList = MutableLiveData<List<Task>>()

    val taskList: LiveData<List<Task>>
        get() = _taskList

    init {
        getTaskList()
    }

    private fun getTaskList() {
        val data = ArrayList<Task>()
        for (i in 9 downTo 0) {
            val time = Calendar.getInstance()
            time.add(Calendar.DAY_OF_MONTH, i)
            data.add(Task(title = "Task", description = "task 1", deadline = time))
        }
        _taskList.value = data.sortedBy { it.deadline }
    }


}