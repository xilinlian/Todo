package com.thoughtworks.todo.repository

import com.thoughtworks.todo.data.entity.User
import com.thoughtworks.todo.login.LoginStatus

interface UserRepository {
    suspend fun findByName(username: String): User?
    suspend fun updateLoginUserStatus(user: User, status: LoginStatus)
    suspend fun loadUserFromLocal(): User?
}
