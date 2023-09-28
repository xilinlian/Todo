package com.thoughtworks.todo.receiver

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Context.NOTIFICATION_SERVICE
import android.content.Intent
import androidx.core.app.NotificationCompat
import com.thoughtworks.todo.R
import com.thoughtworks.todo.common.Constant.EXTRAS_TASK_ID
import com.thoughtworks.todo.common.Constant.EXTRAS_TASK_TITLE
import com.thoughtworks.todo.task.TaskEditActivity

private const val CHANNEL_ID = "todo"

class AlarmReceiver: BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val taskId = intent.getLongExtra(EXTRAS_TASK_ID, 0)
        val taskTitle = intent.getStringExtra(EXTRAS_TASK_TITLE)
        if (taskId != 0L) {
            val notificationManager =
                context.getSystemService(NOTIFICATION_SERVICE) as NotificationManager
            createNotificationChannel(notificationManager)
            val builder = createNotification(context, taskTitle ?: "")

            val resultIntent = Intent(context, TaskEditActivity::class.java)
            resultIntent.putExtra(EXTRAS_TASK_ID, taskId)
            val pendingIntent = PendingIntent.getActivity(
                context,
                taskId.toInt(),
                resultIntent,
                PendingIntent.FLAG_ONE_SHOT or PendingIntent.FLAG_IMMUTABLE
            )

            builder.setContentIntent(pendingIntent)
            notificationManager.notify(taskId.toInt(), builder.build())
        }
    }

    private fun createNotificationChannel(notificationManager: NotificationManager) {
        val notificationChannel =
            NotificationChannel(CHANNEL_ID, "todo list", NotificationManager.IMPORTANCE_DEFAULT)
        notificationChannel.description = "this is a todo list"
        notificationManager.createNotificationChannel(notificationChannel)
    }

    private fun createNotification(
        context: Context,
        taskTitle: String
    ): NotificationCompat.Builder {

        return NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.mipmap.todo_list_logo)
            .setContentTitle("Task Reminder")
            .setContentText("Task: $taskTitle")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
    }
}