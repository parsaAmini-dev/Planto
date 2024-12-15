package ir.androidir.todoapp.di.worker

import ir.androidir.todoapp.domain.intent.IntentManager
import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.domain.notification.ISendNotification

object AlarmWorkerInjector {
    internal var task: UiTask? = null
    internal var notification: ISendNotification? = null
    internal var IIntentManager: IntentManager? = null
}