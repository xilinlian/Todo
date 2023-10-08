package com.thoughtworks.todo.login

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.thoughtworks.todo.repository.UserRepository
import com.thoughtworks.todo.utils.Utils
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(private val userRepository: UserRepository) : ViewModel() {

    val TAG = "sisi"
    private val _formState = MutableLiveData<LoginFormState>()
    val formState: LiveData<LoginFormState>
        get() = _formState

    private val _loginResult = MutableLiveData<LoginResult>()
    val loginResult: LiveData<LoginResult>
        get() = _loginResult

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

    fun login(username: String, password: String) {
        Log.d(TAG, "login: ")
        viewModelScope.launch(Dispatchers.IO) {
            val user = userRepository.findByName(username)
            if (user == null) {
                _loginResult.postValue(LoginResult.Error("用户不存在"))
                return@launch
            }
            if (user.password == Utils.md5(password)) {
                userRepository.updateLoginUserStatus(user, LoginStatus.LOGGED_IN)
             _loginResult.postValue(LoginResult.Success(user))
            } else {
                _loginResult.postValue(LoginResult.Error("密码错误"))
            }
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