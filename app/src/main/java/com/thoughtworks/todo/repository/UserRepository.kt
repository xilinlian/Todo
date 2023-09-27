package com.thoughtworks.todo.repository

import com.thoughtworks.todo.data.entity.User

interface UserRepository {
    suspend fun findByName(username: String): User?
}
