package ir.androidir.todoapp.domain.notification

import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Context.NOTIFICATION_SERVICE
import androidx.core.app.NotificationCompat
import ir.androidir.todoapp.R
import ir.androidir.todoapp.utils.constatns.ALARM_ID
import ir.androidir.todoapp.utils.constatns.NOTIFICATION_CHANEL_ID

class SendNotificationImpl(private val context: Context) : ISendNotification {
    private val notificationManager =
        context.getSystemService(NOTIFICATION_SERVICE) as NotificationManager

    override fun sendAlarmNotification(taskName: String, taskId: Int?, intent: PendingIntent?) {
        val notification = NotificationCompat.Builder(context, NOTIFICATION_CHANEL_ID)
            .setContentTitle(context.getString(R.string.task_alarm))
            .setContentText("It's time to \"$taskName\"")
            .setContentIntent(intent)
            .setSmallIcon(R.mipmap.ic_launcher)
            .build()
        notificationManager.notify(ALARM_ID, notification)
    }
}