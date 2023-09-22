package com.thoughtworks.todo.data.datasource

import android.util.Log
import com.google.gson.Gson
import com.thoughtworks.todo.data.entity.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RemoteDataSource @Inject constructor() {
    suspend fun findByName(username: String): User? = withContext(Dispatchers.IO){
        val httpClient = OkHttpClient()
        val url = "https://twc-android-bootcamp.github.io/fake-data/data/user.json"
        val request = Request.Builder().url(url).build()
        try {
            val response = httpClient.newCall(request).execute()
            if (response.isSuccessful) {
                val responseBody = response.body
                if (responseBody != null) {
                    Log.d("sisi", "user: " + response.body.toString())
                    val user = Gson().fromJson(responseBody.charStream(), User::class.java)
                    if (user.name == username) return@withContext user
                }
            }
        } catch (e: IOException) {
            e.printStackTrace()
        }
        return@withContext null
    }
}
