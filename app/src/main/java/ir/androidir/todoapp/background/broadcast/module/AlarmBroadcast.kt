package ir.androidir.todoapp.background.broadcast.module

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import ir.androidir.todoapp.data.local.database.model.TaskModel
import ir.androidir.todoapp.domain.intent.IntentManagerImpl
import ir.androidir.todoapp.domain.notification.SendNotificationImpl
import ir.androidir.todoapp.utils.constatns.INPUT_NAME_TASK

class AlarmBroadcast : BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent?) {
        val notificationManager = SendNotificationImpl(context!!)
        val intentManager = IntentManagerImpl()
        val task = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU)
            intent?.getParcelableExtra(INPUT_NAME_TASK, TaskModel::class.java)
        else intent?.getParcelableExtra(INPUT_NAME_TASK)

        notificationManager.sendAlarmNotification(
            task?.title ?: "", task?.id, intentManager.alarmNotificationPendingIntent(context)
        )
    }
}