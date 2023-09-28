package com.thoughtworks.todo.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.thoughtworks.todo.common.Constant.MMM_D
import com.thoughtworks.todo.common.Constant.MMM_D_YYYY
import com.thoughtworks.todo.utils.Utils
import java.util.Calendar

@Entity
class Task(
    @PrimaryKey(autoGenerate = true) var id: Long = 0,
    val title: String,
    val description: String = "",
    var done: Boolean = false,
    val deadline: Calendar,
    val reminder: Boolean = false
) {
    fun getFormattedDDL(): String {
        return Utils.dateFormat(deadline, MMM_D)
    }

    fun getFormattedFullDDL(): String {
        return Utils.dateFormat(deadline, MMM_D_YYYY)
    }
}