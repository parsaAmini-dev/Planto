package ir.androidir.todoapp.domain.permission.model

import android.Manifest
import ir.androidir.todoapp.domain.permission.model.AppPermission.Notification

fun AppPermission.getString() : String = when(this) {
        Notification -> Manifest.permission.POST_NOTIFICATIONS
    }
