package ir.androidir.todoapp.background.alarm

import android.app.PendingIntent
import android.content.Context

interface IAlarmService {
    fun scheduleAlarm(context: Context,pendingIntent: PendingIntent,triggerTime:Long)
}