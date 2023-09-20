package com.thoughtworks.todo.login

import android.util.Log
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepositoryImpl @Inject constructor(private val remoteDataSource: RemoteDataSource): UserRepository {
    override suspend fun findByName(username: String): User? {
        Log.d("sisi", "findByName: repo")
        return remoteDataSource.findByName(username)
    }
}