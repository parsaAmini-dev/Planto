package ir.androidir.todoapp.utils.ext

import android.util.Log
import ir.androidir.todoapp.utils.constatns.DEBUG_TAG
import ir.androidir.todoapp.utils.constatns.ERROR_TAG

fun errorLog(msg: Any) = Log.e(ERROR_TAG, msg.toString())
fun debugLog(msg: Any) = Log.d(DEBUG_TAG, msg.toString())