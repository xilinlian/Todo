package com.thoughtworks.todo.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Calendar

@Entity
class Task(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val content: String,
    val done: Boolean = false,
    val deadline: Calendar
)