package ir.androidir.todoapp.permission.service

import android.content.Context
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat
import ir.androidir.todoapp.permission.model.AppPermission
import ir.androidir.todoapp.permission.model.getString

class PermissionServiceImpl : IPermissionService {
    override fun checkPermission(permission: AppPermission, context: Context): Boolean =
        ContextCompat.checkSelfPermission(
            context,
            permission.getString()
        ) == PackageManager.PERMISSION_GRANTED
}