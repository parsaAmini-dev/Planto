package ir.androidir.todoapp.data.local.sharedPreferences

import android.content.Context
import ir.androidir.todoapp.utils.constatns.FIRST_RUN
import ir.androidir.todoapp.utils.ext.sharedPreferences

fun isFirstRun(context: Context) = context.sharedPreferences().getBoolean(FIRST_RUN, true)
fun setFirstRun(context: Context) = context.sharedPreferences().edit().putBoolean(FIRST_RUN, false).commit()