package ir.androidir.todoapp.background.alarm

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context

class AlarmServiceImpl : IAlarmService {
    override fun scheduleAlarm(context: Context, pendingIntent: PendingIntent, triggerTime: Long) =
        (context.getSystemService(Context.ALARM_SERVICE) as AlarmManager)
            .setExact(AlarmManager.RTC_WAKEUP, triggerTime, pendingIntent)
}