package ir.androidir.todoapp.domain.notification

import android.app.PendingIntent

interface ISendNotification {
    fun sendAlarmNotification(taskName: String, taskId: Int?,intent: PendingIntent?)
}