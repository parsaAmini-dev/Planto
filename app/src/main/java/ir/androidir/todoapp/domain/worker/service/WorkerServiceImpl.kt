package ir.androidir.todoapp.domain.worker.service

import android.content.Context
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequest
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequest
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import ir.androidir.todoapp.di.worker.AlarmWorkerInjector
import ir.androidir.todoapp.domain.intent.IntentManager
import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.domain.notification.ISendNotification
import ir.androidir.todoapp.domain.worker.module.AlarmWorker
import java.util.concurrent.TimeUnit

class WorkerServiceImpl(
    context: Context,
    private val notification: ISendNotification,
    private val intentManager: IntentManager
) : IWorkerService {
    private val workManager = WorkManager.getInstance(context)

    override fun startOneTimeWorker(worker: OneTimeWorkRequest, name: String) {
        workManager
            .beginUniqueWork(name, ExistingWorkPolicy.REPLACE, worker)
            .enqueue()
    }

    override fun buildAlarmWorkRequest(
        delay: Long,
        timeUnit: TimeUnit,
        tag: String
    ): OneTimeWorkRequest =
        OneTimeWorkRequestBuilder<AlarmWorker>()
            .setInitialDelay(delay, timeUnit)
            .addTag(tag)
            .build()

    override fun injectAlarmWorkerData(task: UiTask) {
        AlarmWorkerInjector.task = task
        AlarmWorkerInjector.notification = notification
        AlarmWorkerInjector.IIntentManager = intentManager
    }
}