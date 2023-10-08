package com.thoughtworks.todo.utils

import com.thoughtworks.todo.data.entity.User

object UserContext {
    private var user: User? = null

    fun setUser(user: User) {
        this.user = user
    }

    fun getUser(): User? {
        return user
    }
}