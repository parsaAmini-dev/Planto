package ir.androidir.todoapp.data.local.sharedPreferences

import android.content.Context
import ir.androidir.todoapp.domain.enums.Language
import ir.androidir.todoapp.utils.constatns.APP_LANGUAGE
import ir.androidir.todoapp.utils.ext.sharedPreferences
import ir.androidir.todoapp.utils.ext.toLanguage

fun getLocaleLanguage(context: Context) =
    context.sharedPreferences().getString(APP_LANGUAGE, "fa")?.toLanguage() ?: Language.Fa

fun setLocaleLanguage(context: Context, language: Language) =
    context.sharedPreferences().edit().putString(APP_LANGUAGE, language.toString()).commit()