package com.thoughtworks.todo.repository

import com.thoughtworks.todo.data.entity.Task

interface TaskRepository {
    suspend fun save(task: Task): Task
    suspend fun getAllTasks(): List<Task>
    suspend fun deleteAll()
    suspend fun update(task: Task)
    suspend fun findById(taskId: Long): Task?
    suspend fun delete(task: Task)

}
