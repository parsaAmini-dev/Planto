package ir.androidir.todoapp.utils.ext

import android.content.Context
import ir.androidir.todoapp.utils.constatns.SHARED_PREFERENCES

fun Context.sharedPreferences(name: String = SHARED_PREFERENCES, mode: Int = Context.MODE_PRIVATE) =
    this.getSharedPreferences(name, mode)