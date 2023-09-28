package com.thoughtworks.todo.task

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.thoughtworks.todo.data.entity.Task
import com.thoughtworks.todo.repository.TaskRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TaskListViewModel @Inject constructor(private val taskRepository: TaskRepository) :
    ViewModel() {
    private val _taskList = MutableLiveData<List<Task>>()

    val taskList: LiveData<List<Task>>
        get() = _taskList

    init {
        getTaskList()
    }

    private fun getTaskList() {
        viewModelScope.launch(Dispatchers.IO) {
            val tasks = taskRepository.getAllTasks()
            _taskList.postValue(sortTasks(tasks))
        }
    }

    fun checkTask(task: Task) {
        viewModelScope.launch(Dispatchers.IO) {
            Log.d("sisi", "checkTask: vm" + task.toString())
            try {
                taskRepository.update(task)
                val sortTasks = updateTaskList(task)
                _taskList.postValue(sortTasks)
            } catch (error: Error) {
                error.printStackTrace()
            }
         }
    }

    private fun sortTasks(tasks: List<Task>) =
        tasks.sortedWith(compareBy({ it.done }, { it.deadline }))

    private fun updateTaskList(task: Task): List<Task> {
        val currentList = taskList.value!!.toMutableList()
        currentList.remove(task)
        currentList.add(task)
        return sortTasks(currentList)
    }


}