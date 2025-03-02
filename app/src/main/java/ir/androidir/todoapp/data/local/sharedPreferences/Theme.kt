package ir.androidir.todoapp.data.local.sharedPreferences

import android.content.Context
import ir.androidir.todoapp.domain.enums.Language
import ir.androidir.todoapp.domain.enums.Themes
import ir.androidir.todoapp.utils.constatns.APP_LANGUAGE
import ir.androidir.todoapp.utils.constatns.APP_THEME
import ir.androidir.todoapp.utils.ext.sharedPreferences
import ir.androidir.todoapp.utils.ext.toLanguage
import ir.androidir.todoapp.utils.ext.toTheme

fun getAppTheme(context: Context) =
    context.sharedPreferences().getString(APP_THEME, "default")?.toTheme() ?: Themes.Default

fun setAppTheme(context: Context, theme: Themes) =
    context.sharedPreferences().edit().putString(APP_THEME, theme.toString()).commit()