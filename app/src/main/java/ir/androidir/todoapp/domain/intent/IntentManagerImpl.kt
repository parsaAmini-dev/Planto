package ir.androidir.todoapp.domain.intent

import android.app.PendingIntent
import android.content.Context
import ir.androidir.todoapp.data.local.database.model.TaskModel

class IntentManagerImpl : IntentManager {
    override fun alarmNotificationPendingIntent(context: Context): PendingIntent =
        AlarmIntent.getAlarmNotificationIntent(context)

    override fun alarmBroadcastPendingIntent(context: Context, taskModel: TaskModel): PendingIntent =
        AlarmIntent.getAlarmBroadcastIntent(context, taskModel)
}
