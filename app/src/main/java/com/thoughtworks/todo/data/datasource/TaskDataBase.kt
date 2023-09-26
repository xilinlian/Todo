package com.thoughtworks.todo.data.datasource

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.thoughtworks.todo.data.entity.Task

@Database(entities = [Task::class], version = 1)
@TypeConverters(DateConverters::class)
abstract class TaskDataBase: RoomDatabase() {
    abstract fun taskDataSource(): TaskDataSource
}