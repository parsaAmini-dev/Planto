package ir.androidir.todoapp.domain.intent

import android.app.PendingIntent
import android.content.Context
import ir.androidir.todoapp.data.local.database.model.TaskModel

interface IntentManager {
    fun alarmNotificationPendingIntent(context: Context) :PendingIntent
    fun alarmBroadcastPendingIntent(context: Context,taskModel: TaskModel) :PendingIntent
}