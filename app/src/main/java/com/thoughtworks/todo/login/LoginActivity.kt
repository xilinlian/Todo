package com.thoughtworks.todo.login

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.thoughtworks.todo.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}