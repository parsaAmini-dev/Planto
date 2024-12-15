package ir.androidir.todoapp.domain.worker.service

import androidx.work.OneTimeWorkRequest
import androidx.work.PeriodicWorkRequest
import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.utils.constatns.ALARM_WORKER
import ir.androidir.todoapp.utils.constatns.DATE_WORKER
import java.util.concurrent.TimeUnit

interface IWorkerService {
    fun startOneTimeWorker(worker: OneTimeWorkRequest, name: String)

    fun buildAlarmWorkRequest(
        delay: Long = 0,
        timeUnit: TimeUnit = TimeUnit.MILLISECONDS,
        tag: String = ALARM_WORKER
    ): OneTimeWorkRequest
    /**AlarmWorker needs some parameters which we should inject them through an object because it's not possible to pass them directly to worker's constructor **/
    fun injectAlarmWorkerData(task: UiTask)
}