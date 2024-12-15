package ir.androidir.todoapp.permission.service

import android.content.Context
import androidx.fragment.app.FragmentActivity
import ir.androidir.todoapp.permission.model.AppPermission

interface IPermissionService {
    fun checkPermission(permission: AppPermission, context: Context): Boolean
}