package ir.androidir.todoapp.domain.permission.service

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat
import ir.androidir.todoapp.data.local.sharedPreferences.setChineseManufacturerPermission
import ir.androidir.todoapp.domain.permission.model.AppPermission
import ir.androidir.todoapp.domain.permission.model.ChineseManufacturerPermission
import ir.androidir.todoapp.domain.permission.model.getString

class PermissionServiceImpl : IPermissionService {
    override fun checkPermission(permission: AppPermission, context: Context): Boolean =
        ContextCompat.checkSelfPermission(
            context,
            permission.getString()
        ) == PackageManager.PERMISSION_GRANTED

    /**This function is only for chinese manufacturer devices and can be used only once  **/
    override fun grantChineseManufacturerPermission(context: Context) {
        setChineseManufacturerPermission(context, true)
        ChineseManufacturerPermission().invoke(context)
    }
}