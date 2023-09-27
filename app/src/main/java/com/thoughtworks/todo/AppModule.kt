package com.thoughtworks.todo

import android.app.Application
import androidx.room.Room
import com.thoughtworks.todo.data.datasource.RemoteDataSource
import com.thoughtworks.todo.data.datasource.TaskDataBase
import com.thoughtworks.todo.data.datasource.TaskDataSource
import com.thoughtworks.todo.repository.UserRepository
import com.thoughtworks.todo.repository.TaskRepositoryImpl
import com.thoughtworks.todo.repository.UserRepositoryImpl
import com.thoughtworks.todo.repository.TaskRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideRemoteDataSource(): RemoteDataSource {
        return RemoteDataSource()
    }

    @Provides
    @Singleton
    fun provideUserRepository(remoteDataSource: RemoteDataSource): UserRepository {
        return UserRepositoryImpl(remoteDataSource)
    }

    @Provides
    @Singleton
    fun provideTaskDataBase(app: Application): TaskDataBase {
        return Room.databaseBuilder(
            app,
            TaskDataBase::class.java,
            "task_database"
        ).build()
    }

    @Provides
    @Singleton
    fun provideTaskDataSource(taskDataBase: TaskDataBase): TaskDataSource {
        return taskDataBase.taskDataSource()
    }

    @Provides
    @Singleton
    fun provideTaskRepository(taskDataSource: TaskDataSource): TaskRepository {
        return TaskRepositoryImpl(taskDataSource)
    }
}