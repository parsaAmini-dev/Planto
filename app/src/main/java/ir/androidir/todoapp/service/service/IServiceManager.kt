package ir.androidir.todoapp.service.service

import android.content.Context
import android.content.Intent

interface IServiceManager {
    fun startService(
        service: Class<*>,
        triggerTime: Long,
        context: Context,
        extras: (Intent.() -> Intent)? = null
    )
}