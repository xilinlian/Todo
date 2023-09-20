package com.thoughtworks.todo.login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class LoginViewModel : ViewModel() {

    private val _formState = MutableLiveData<LoginFormState>()
    val formState: LiveData<LoginFormState>
        get() = _formState

    fun formValidation(username: String, password: String) {
        val isUsernameValid = usernameValidation(username)
        val isPasswordValid = passwordValidation(password)
        if (!isUsernameValid) {
            _formState.postValue(
                LoginFormState(
                    isValid = false,
                    usernameError = "用户名必须是3 ~ 12为字母或数字"
                )
            )
        }
        if (!isPasswordValid) {
            _formState.postValue(
                LoginFormState(
                    isValid = false,
                    passwordError = "密码长度必须是6 ~ 18位字符",
                )
            )
        }
        if (isUsernameValid && isPasswordValid) {
            _formState.postValue(LoginFormState(isValid = true))
        }
    }

    private fun usernameValidation(username: String): Boolean {
        val regex = Regex("^[a-zA-Z0-9]{3,12}$")
        return regex.matches(username)
    }

    private fun passwordValidation(password: String): Boolean {
        val length = password.trim().length
        return length in 6..18
    }
}