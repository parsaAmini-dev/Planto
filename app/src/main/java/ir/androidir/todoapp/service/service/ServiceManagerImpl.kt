package ir.androidir.todoapp.service.service

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.annotation.RequiresApi
import ir.androidir.todoapp.data.local.database.model.TaskModel
import ir.androidir.todoapp.service.module.AlarmService
import ir.androidir.todoapp.utils.constatns.ALARM_SERVICE
import ir.androidir.todoapp.utils.constatns.INPUT_NAME_TASK
import ir.androidir.todoapp.utils.ext.debugLog
import ir.androidir.todoapp.utils.ext.isNull

class ServiceManagerImpl : IServiceManager {

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun startService(
        service: Class<*>, triggerTime: Long, context: Context,
        extras: (Intent.() -> Intent)?
    ) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent(context, AlarmService::class.java)

        val extraIntent = extras?.invoke(intent)

        val pIntent = PendingIntent.getService(
            context,
            ALARM_SERVICE,
            extraIntent ?: intent,
            PendingIntent.FLAG_IMMUTABLE
        )

        alarmManager.set(AlarmManager.RTC_WAKEUP, triggerTime, pIntent)
    }

}
