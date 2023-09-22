package com.thoughtworks.todo.login

import com.thoughtworks.todo.data.entity.User

sealed class LoginResult {
    data class Success(val user: User): LoginResult()
    data class Error(val message: String): LoginResult()
}