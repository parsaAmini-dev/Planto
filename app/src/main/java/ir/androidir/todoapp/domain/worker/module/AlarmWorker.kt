package ir.androidir.todoapp.domain.worker.module

import android.content.Context
import android.util.Log
import androidx.work.Worker
import androidx.work.WorkerParameters
import ir.androidir.todoapp.di.worker.AlarmWorkerInjector
import java.util.Calendar

class AlarmWorker(
    private val context: Context,
    workerParams: WorkerParameters,
) :
    Worker(context, workerParams) {
    private val task = AlarmWorkerInjector.task
    private val notificationService = AlarmWorkerInjector.notification
    private val intentManager = AlarmWorkerInjector.IIntentManager

    override fun doWork(): Result {
        return try {
            val time = Calendar.getInstance().time
            Log.v(
                "AlarmWorker",
                "Worker has been started.The worker id is : $id\nThe time is : $time"
            )

            postNotification()

            Result.success()
        } catch (exception: Exception) {
            Log.e("AlarmWorker", "An exception happened : ${exception.message!!}")
            Result.failure()
        }
    }

    private fun postNotification() {
        notificationService
            ?.sendAlarmNotification(
                task?.title ?: "",
                task?.id,
                intentManager?.alarmPendingIntent(context)
            )
        val time = Calendar.getInstance().time
        Log.v("AlarmWorker", "Notification has been sent in $time")
    }

}


