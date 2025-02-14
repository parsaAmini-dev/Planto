package ir.androidir.todoapp.utils

import android.content.Context
import android.os.Build
import android.os.Handler
import android.os.Looper
import ir.androidir.todoapp.R
import ir.androidir.todoapp.utils.simpleDate.now

fun startTimer(time:Long,block: () -> Unit) =
    Handler(Looper.getMainLooper()).postDelayed({ block() }, time)

fun availableTxt(value: Boolean,context: Context) =
    if (value) context.getString(R.string.available) else context.getString(R.string.none)

fun random(range: IntRange = 0..Int.MAX_VALUE) = range.random()

fun isDeviceChinese(): Boolean =
    when {
        Build.MANUFACTURER.equals("xiaomi", ignoreCase = true) -> true

        Build.MANUFACTURER.equals("oppo", ignoreCase = true) -> true

        Build.MANUFACTURER.equals("vivo", ignoreCase = true) -> true

        Build.MANUFACTURER.equals("huawei", ignoreCase = true) -> true
        else -> false
    }

