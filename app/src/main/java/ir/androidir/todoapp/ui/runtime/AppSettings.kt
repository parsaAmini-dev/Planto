@file:Suppress("DEPRECATION")

package ir.androidir.todoapp.ui.runtime

import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import androidx.appcompat.app.AppCompatDelegate
import ir.androidir.todoapp.data.local.sharedPreferences.getAppTheme
import ir.androidir.todoapp.data.local.sharedPreferences.getLocaleLanguage
import ir.androidir.todoapp.data.local.sharedPreferences.setLocaleLanguage
import ir.androidir.todoapp.domain.enums.Language
import ir.androidir.todoapp.domain.enums.Themes
import java.util.Locale

object AppSettings {
    fun setAppLocale(
        context: Context,
        language: Language = getLocaleLanguage(context),
        restartActivity: Boolean = true
    ) {
        val locale = Locale(language.toString())
        Locale.setDefault(locale)
        val config = Configuration(context.resources.configuration)
        config.setLocale(locale)
        context.resources.updateConfiguration(config, context.resources.displayMetrics)

        // Only changes the preferences value when the language is changed
        if (language != getLocaleLanguage(context))
            setLocaleLanguage(context, language)

        if (restartActivity) {
            val intent = Intent(context, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TASK.or(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
        }
    }

    fun setAppTheme(context: Context, theme: Themes = getAppTheme(context)) {
        when (theme) {
            Themes.Light -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            Themes.Dark -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            Themes.Default -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)
        }
        // Only changes the preferences value when the language is changed
        if (theme != getAppTheme(context))
            ir.androidir.todoapp.data.local.sharedPreferences.setAppTheme(context, theme)
    }

}