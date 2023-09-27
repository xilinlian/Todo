package com.thoughtworks.todo.repository

import com.thoughtworks.todo.data.datasource.RemoteDataSource
import com.thoughtworks.todo.data.entity.User
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepositoryImpl @Inject constructor(private val remoteDataSource: RemoteDataSource):
    UserRepository {
    override suspend fun findByName(username: String): User? {
        return remoteDataSource.findByName(username)
    }
}