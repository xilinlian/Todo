package com.thoughtworks.todo.task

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
class TaskEditViewModel @Inject constructor(private val taskRepository: TaskRepository) :
    ViewModel() {

    private val _savedTask = MutableLiveData<Task>()
    private val _initializedTask = MutableLiveData<Task>()
    val initializedTask: LiveData<Task>
        get() = _initializedTask
    val savedTask: LiveData<Task>
        get() = _savedTask

    fun saveTaskWithReminder(task: Task) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val savedTask = taskRepository.save(task)
                _savedTask.postValue(savedTask)
            } catch (e: Error) {
                e.printStackTrace()
            }
        }
    }

    fun deleteAllTasks() {
        viewModelScope.launch {
            taskRepository.deleteAll()
        }
    }

    fun findById(taskId: Long) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                _initializedTask.postValue(taskRepository.findById(taskId))
            } catch (e: Error) {
                e.printStackTrace()
            }
        }
    }

    fun checkTask(isDone: Boolean) {
        _initializedTask.value?.done = isDone
        viewModelScope.launch(Dispatchers.IO) {
            initializedTask.value?.let { taskRepository.update(it) }
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                taskRepository.delete(task)
            } catch (e: Error) {
                e.printStackTrace()
            }
        }
    }

}