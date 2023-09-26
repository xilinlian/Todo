package com.thoughtworks.todo.repository

import android.util.Log
import com.thoughtworks.todo.data.datasource.TaskDataSource
import com.thoughtworks.todo.data.entity.Task
import com.thoughtworks.todo.task.TaskRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TaskRepositoryImpl @Inject constructor(private val taskDataSource: TaskDataSource): TaskRepository {
    override suspend fun save(task: Task){
        Log.d("sisi", "save: " + task.title)
        taskDataSource.save(task)
    }
}