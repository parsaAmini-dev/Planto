package ir.androidir.todoapp.domain.intent

import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import ir.androidir.todoapp.ui.runtime.MainActivity
import ir.androidir.todoapp.utils.constatns.ALARM_CHANEL
import ir.androidir.todoapp.utils.constatns.ALARM_ID

object AlarmIntent {
    fun getAlarmIntent(context: Context): PendingIntent {
        val intentNotification = Intent(context, MainActivity::class.java)
        intentNotification.flags = Intent.FLAG_ACTIVITY_NEW_TASK.or(Intent.FLAG_ACTIVITY_CLEAR_TASK)

        return PendingIntent.getActivity(
            context,
            ALARM_ID,
            intentNotification,
            PendingIntent.FLAG_IMMUTABLE
        )
    }
}