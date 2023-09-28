package com.thoughtworks.todo.repository

import com.thoughtworks.todo.data.datasource.TaskDataSource
import com.thoughtworks.todo.data.entity.Task
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TaskRepositoryImpl @Inject constructor(private val taskDataSource: TaskDataSource):
    TaskRepository {
    override suspend fun save(task: Task): Task {
        return taskDataSource.saveTask(task)
    }

    override suspend fun getAllTasks(): List<Task> {
        return taskDataSource.findAllTasks()
    }

    override suspend fun deleteAll() {
        taskDataSource.deleteAll()
    }
}