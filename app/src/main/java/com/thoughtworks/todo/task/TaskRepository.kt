package com.thoughtworks.todo.task

import com.thoughtworks.todo.data.entity.Task

interface TaskRepository {
    suspend fun save(task: Task)

}
