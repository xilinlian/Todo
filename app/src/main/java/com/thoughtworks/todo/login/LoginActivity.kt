package com.thoughtworks.todo.login

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.app.AppCompatActivity
import com.thoughtworks.todo.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.usernameInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val username = s.toString()
                if (usernameValidation(username)) {
                    binding.loginButton.isEnabled = true
                } else {
                    binding.loginButton.isEnabled = false
                    binding.usernameInput.error = "用户名必须是3 ~ 12为字母或数字"
                }
            }

            override fun afterTextChanged(s: Editable?) {
            }

        })

        binding.passwordInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val password = s.toString()
                if(passwordValidation(password)) {
                    binding.loginButton.isEnabled = true
                } else {
                    binding.loginButton.isEnabled = false
                    binding.passwordInput.error = "密码长度必须是6 ~ 18位字符"
                }
            }

            override fun afterTextChanged(s: Editable?) {
            }

        })
    }

    private fun passwordValidation(password: String): Boolean {
        val length = password.trim().length
        return length in 6..18
    }

    private fun usernameValidation(username: String): Boolean {
        val regex = Regex("^[a-zA-Z0-9]{3,12}$")
        return regex.matches(username)
    }
}