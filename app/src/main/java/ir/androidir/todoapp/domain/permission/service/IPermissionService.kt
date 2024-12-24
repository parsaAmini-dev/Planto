package ir.androidir.todoapp.domain.permission.service

import android.content.Context
import android.content.Intent
import ir.androidir.todoapp.domain.permission.model.AppPermission

interface IPermissionService {
    fun checkPermission(permission: AppPermission, context: Context): Boolean

    /**This function is only for chinese manufacturer devices and can be used only once  **/
    fun grantChineseManufacturerPermission(context: Context)
}