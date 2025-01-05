package ir.androidir.todoapp.data.local.sharedPreferences

import android.content.Context
import ir.androidir.todoapp.domain.enums.TaskLayouts
import ir.androidir.todoapp.utils.constatns.SHARED_PREFERENCES
import ir.androidir.todoapp.utils.ext.sharedPreferences

fun getTaskLayouts(context: Context, taskLayouts: TaskLayouts): Boolean =
    context.sharedPreferences().getBoolean(taskLayouts.toString(), true)

fun putTasksLayouts(
    context: Context,
    newValue: Pair<TaskLayouts, Boolean>
) =
    context.sharedPreferences().edit().putBoolean(newValue.first.toString(), newValue.second).apply()