package ir.androidir.todoapp.data.local.sharedPreferences

import android.content.Context
import ir.androidir.todoapp.utils.constatns.CHINESE_MANUFACTURER_PERMISSION
import ir.androidir.todoapp.utils.constatns.SHARED_PREFERENCES
import ir.androidir.todoapp.utils.ext.sharedPreferences
import ir.androidir.todoapp.utils.isDeviceChinese

fun getChineseManufacturerPermission(context: Context) =
    if (isDeviceChinese())
        context.sharedPreferences().getBoolean(CHINESE_MANUFACTURER_PERMISSION, false)
    else true

fun setChineseManufacturerPermission(context: Context, value: Boolean) =
    context.sharedPreferences().edit()
        .putBoolean(CHINESE_MANUFACTURER_PERMISSION, value).commit()
