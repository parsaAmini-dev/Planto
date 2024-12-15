package ir.androidir.todoapp.domain.intent

import android.app.PendingIntent
import android.content.Context

class IntentManagerImpl : IntentManager {
    override fun alarmPendingIntent(context: Context): PendingIntent =
        AlarmIntent.getAlarmIntent(context)
}
