package ir.androidir.todoapp.data.local.sharedPreferences

import android.content.Context
import ir.androidir.todoapp.utils.constatns.CHINESE_MANUFACTURER_PERMISSION
import ir.androidir.todoapp.utils.constatns.SHARED_PREFERENCES
import ir.androidir.todoapp.utils.isDeviceChinese

fun getChineseManufacturerPermission(context: Context) =
    if (isDeviceChinese())
        context.getSharedPreferences(SHARED_PREFERENCES, Context.MODE_PRIVATE)
            .getBoolean(CHINESE_MANUFACTURER_PERMISSION, false)
    else true

fun setChineseManufacturerPermission(context: Context, value: Boolean) =
    context.getSharedPreferences(SHARED_PREFERENCES, Context.MODE_PRIVATE).edit()
        .putBoolean(CHINESE_MANUFACTURER_PERMISSION, value).commit()
