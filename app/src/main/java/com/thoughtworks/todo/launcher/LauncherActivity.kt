package com.thoughtworks.todo.launcher

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.lifecycle.lifecycleScope
import com.thoughtworks.todo.login.LoginActivity
import com.thoughtworks.todo.repository.UserRepository
import com.thoughtworks.todo.task.TaskListActivity
import com.thoughtworks.todo.utils.UserContext
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class LauncherActivity: ComponentActivity() {

    @Inject lateinit var userRepository: UserRepository
    override fun onCreate(savedStateHandle: Bundle?) {
        super.onCreate(savedStateHandle)
        lifecycleScope.launch {
            loginFromLocalIfExists()
        }
    }

    private suspend fun loginFromLocalIfExists() {
        val user = userRepository.loadUserFromLocal()
        if (user == null) {
            Intent(this@LauncherActivity, LoginActivity::class.java).apply {
                startActivity(this)
                finish()
            }
        } else {
            UserContext.setUser(user)
            goToTodoHome()
        }
    }

    private fun goToTodoHome() {
        Intent(this@LauncherActivity, TaskListActivity::class.java).apply {
            startActivity(this)
            finish()
        }
    }
}