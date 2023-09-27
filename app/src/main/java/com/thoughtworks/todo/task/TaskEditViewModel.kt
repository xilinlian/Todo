package com.thoughtworks.todo.task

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
    fun saveTask(task: Task) {
        viewModelScope.launch(Dispatchers.IO) {
            taskRepository.save(task)
        }
    }

    fun deleteAllTasks() {
        viewModelScope.launch {
            taskRepository.deleteAll()
        }
    }

}