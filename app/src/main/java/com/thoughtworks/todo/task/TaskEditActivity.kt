package com.thoughtworks.todo.task

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.thoughtworks.todo.R

class TaskEditActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task_edit)
    }
}