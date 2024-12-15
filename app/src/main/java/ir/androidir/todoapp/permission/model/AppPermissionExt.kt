package ir.androidir.todoapp.permission.model

import android.Manifest
import ir.androidir.todoapp.permission.model.AppPermission.Notification

fun AppPermission.getString() : String = when(this) {
        Notification -> Manifest.permission.POST_NOTIFICATIONS
    }
