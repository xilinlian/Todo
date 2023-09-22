package com.thoughtworks.todo.repository

import android.util.Log
import com.thoughtworks.todo.data.datasource.RemoteDataSource
import com.thoughtworks.todo.data.entity.User
import com.thoughtworks.todo.login.UserRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepositoryImpl @Inject constructor(private val remoteDataSource: RemoteDataSource):
    UserRepository {
    override suspend fun findByName(username: String): User? {
        Log.d("sisi", "findByName: repo")
        return remoteDataSource.findByName(username)
    }
}