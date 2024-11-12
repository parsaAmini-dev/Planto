package ir.androidir.todoapp.data.local.sharedPreferences

import android.content.Context
import ir.androidir.todoapp.domain.enums.TaskLayouts
import ir.androidir.todoapp.utils.constatns.SHARED_PREFERENCES
import ir.androidir.todoapp.utils.ext.debugLog

fun getTaskLayouts(context: Context, taskLayouts: TaskLayouts): Boolean {
    val sharedPref = context.getSharedPreferences(SHARED_PREFERENCES, Context.MODE_PRIVATE)
    return sharedPref.getBoolean(taskLayouts.toString(), true)
}

fun putTasksLayouts(
    context: Context,
    newValue: Pair<TaskLayouts, Boolean>
) {
    val sharedPref = context.getSharedPreferences(SHARED_PREFERENCES, Context.MODE_PRIVATE)
    sharedPref.edit().putBoolean(newValue.first.toString(), newValue.second).apply()
}