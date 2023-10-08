package com.thoughtworks.todo.data

import android.app.Application
import com.google.gson.Gson
import com.thoughtworks.todo.data.entity.User
import com.thoughtworks.todo.login.LoginStatus
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

private const val TODO_SETTINGS = "todo"

private const val TODO_LOGIN_USER = "login_user"

@Singleton
class LocalDataSource @Inject constructor(private val app: Application) {
    suspend fun updateLoginUserStatus(user: User, status: LoginStatus) {
        withContext(Dispatchers.IO) {
            val preferences = app.getSharedPreferences(TODO_SETTINGS, Application.MODE_PRIVATE)
            if(status == LoginStatus.LOGGED_IN) {
                preferences.edit().putString(TODO_LOGIN_USER, Gson().toJson(user)).apply()
            } else {
                preferences.edit().remove(TODO_LOGIN_USER).apply()
            }
        }
    }
}
