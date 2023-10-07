package com.thoughtworks.todo.data.datasource

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.REPLACE
import androidx.room.Query
import androidx.room.Update
import com.thoughtworks.todo.data.entity.Task

@Dao
interface TaskDataSource {

    @Insert(onConflict = REPLACE, entity = Task::class)
    suspend fun save(task: Task): Long

    suspend fun saveTask(task: Task): Task {
        val id = save(task)
        task.id = id
        return task
    }

    @Query("SELECT * FROM task")
    suspend fun findAllTasks(): List<Task>

    @Query("DELETE FROM task")
    suspend fun deleteAll()

    @Update
    fun update(task: Task)

    @Query("SELECT * FROM task WHERE id = :taskId")
    fun findById(taskId: Long): Task?

    @Delete
    fun delete(task: Task)

}
