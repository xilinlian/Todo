package com.thoughtworks.todo.data.datasource

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.REPLACE
import com.thoughtworks.todo.data.entity.Task

@Dao
interface TaskDataSource {

    @Insert(onConflict = REPLACE, entity = Task::class)
    suspend fun save(task: Task)

}
