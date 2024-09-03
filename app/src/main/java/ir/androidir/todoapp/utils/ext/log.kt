package ir.androidir.todoapp.utils.ext

import android.util.Log
import ir.androidir.todoapp.utils.DEBUG_TAG
import ir.androidir.todoapp.utils.ERROR_TAG

fun errorLog(msg: String) = Log.e(ERROR_TAG, msg)
fun debugLog(msg: String) = Log.e(DEBUG_TAG, msg)