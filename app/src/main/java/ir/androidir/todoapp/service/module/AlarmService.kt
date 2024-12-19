package ir.androidir.todoapp.service.module

import android.app.Service
import android.content.Intent
import android.os.Build
import android.os.IBinder
import ir.androidir.todoapp.data.local.database.model.TaskModel
import ir.androidir.todoapp.domain.intent.IntentManagerImpl
import ir.androidir.todoapp.domain.notification.SendNotificationImpl
import ir.androidir.todoapp.utils.constatns.INPUT_NAME_TASK
import ir.androidir.todoapp.utils.ext.debugLog

class AlarmService : Service() {
    override fun onBind(intent: Intent): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val notificationManager = SendNotificationImpl(applicationContext)
        val intentManager = IntentManagerImpl()
        val task = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU)
            intent?.getParcelableExtra(INPUT_NAME_TASK, TaskModel::class.java)
        else intent?.getParcelableExtra(INPUT_NAME_TASK)

        notificationManager.sendAlarmNotification(
            task?.title ?: "", task?.id, intentManager.alarmPendingIntent(applicationContext)
        )
        return START_NOT_STICKY
    }
}