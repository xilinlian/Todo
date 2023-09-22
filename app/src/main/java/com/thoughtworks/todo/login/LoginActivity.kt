package com.thoughtworks.todo.login

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.thoughtworks.todo.task.TaskListActivity
import com.thoughtworks.todo.databinding.ActivityLoginBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class LoginActivity : AppCompatActivity() {
    val TAG = "sisi"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val viewModel: LoginViewModel by viewModels()
        val binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val inputTextWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
            }
            override fun afterTextChanged(s: Editable?) {
                viewModel.formValidation(binding.usernameInput.text.toString(), binding.passwordInput.text.toString())
            }
        }
        binding.usernameInput.addTextChangedListener(inputTextWatcher)
        binding.passwordInput.addTextChangedListener(inputTextWatcher)

        viewModel.formState.observe(this) {
            binding.loginButton.isEnabled = it.isValid
            if (it.passwordError != null) binding.passwordInput.error = it.passwordError
            if (it.usernameError != null) binding.usernameInput.error = it.usernameError
        }

        viewModel.loginResult.observe(this) { result ->
            when(result) {
                is LoginResult.Success -> {
                    Log.d(TAG, "intent to home")
                    val intent = Intent(this, TaskListActivity::class.java)
                    startActivity(intent)
                }
                is LoginResult.Error -> {
                    Toast.makeText(this, result.message, Toast.LENGTH_LONG).show()
                }
            }
        }

        binding.loginButton.setOnClickListener {
            Log.d(TAG, "onCreate: click")
            viewModel.login(binding.usernameInput.text.toString(), binding.passwordInput.text.toString())
        }
    }
}