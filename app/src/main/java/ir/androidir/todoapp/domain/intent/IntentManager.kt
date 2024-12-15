package ir.androidir.todoapp.domain.intent

import android.app.PendingIntent
import android.content.Context

interface IntentManager {
    fun alarmPendingIntent(context: Context) :PendingIntent
}