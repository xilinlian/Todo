package com.thoughtworks.todo.login

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
class User(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val password: String
)
