package com.thoughtworks.todo.login

interface UserRepository {
    suspend fun findByName(username: String): User?
}
