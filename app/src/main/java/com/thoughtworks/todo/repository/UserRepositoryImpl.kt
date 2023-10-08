package com.thoughtworks.todo.repository

import com.thoughtworks.todo.data.LocalDataSource
import com.thoughtworks.todo.data.datasource.RemoteDataSource
import com.thoughtworks.todo.data.entity.User
import com.thoughtworks.todo.login.LoginStatus
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepositoryImpl @Inject constructor(
    private val remoteDataSource: RemoteDataSource,
    private val localDataSource: LocalDataSource
):
    UserRepository {
    override suspend fun findByName(username: String): User? {
        return remoteDataSource.findByName(username)
    }

    override suspend fun updateLoginUserStatus(user: User, status: LoginStatus) {
        localDataSource.updateLoginUserStatus(user, status)
    }

    override suspend fun loadUserFromLocal(): User? {
        return localDataSource.loadUserFromLocal()
    }
}