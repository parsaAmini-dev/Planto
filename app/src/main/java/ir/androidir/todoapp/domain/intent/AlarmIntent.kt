package ir.androidir.todoapp.domain.intent

import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import ir.androidir.todoapp.background.broadcast.module.AlarmBroadcast
import ir.androidir.todoapp.data.local.database.model.TaskModel
import ir.androidir.todoapp.ui.runtime.MainActivity
import ir.androidir.todoapp.utils.constatns.ALARM_BROADCAST
import ir.androidir.todoapp.utils.constatns.ALARM_CHANEL
import ir.androidir.todoapp.utils.constatns.ALARM_ID
import ir.androidir.todoapp.utils.constatns.INPUT_NAME_TASK

object AlarmIntent {
    fun getAlarmNotificationIntent(context: Context): PendingIntent {
        val intentNotification = Intent(context, MainActivity::class.java)
        intentNotification.flags = Intent.FLAG_ACTIVITY_NEW_TASK.or(Intent.FLAG_ACTIVITY_CLEAR_TASK)

        return PendingIntent.getActivity(
            context,
            ALARM_ID,
            intentNotification,
            PendingIntent.FLAG_IMMUTABLE
        )
    }

    fun getAlarmBroadcastIntent(context: Context, taskModel: TaskModel): PendingIntent {
        val intent = Intent(context, AlarmBroadcast::class.java)
        intent.putExtra(INPUT_NAME_TASK, taskModel)

        return PendingIntent
            .getBroadcast(context, ALARM_BROADCAST, intent, PendingIntent.FLAG_IMMUTABLE)
    }
}