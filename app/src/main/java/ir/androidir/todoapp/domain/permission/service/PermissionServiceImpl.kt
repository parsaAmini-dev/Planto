package ir.androidir.todoapp.domain.permission.service

import android.content.Context
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat
import ir.androidir.todoapp.domain.permission.model.AppPermission
import ir.androidir.todoapp.domain.permission.model.getString

class PermissionServiceImpl : IPermissionService {
    override fun checkPermission(permission: AppPermission, context: Context): Boolean =
        ContextCompat.checkSelfPermission(
            context,
            permission.getString()
        ) == PackageManager.PERMISSION_GRANTED
}