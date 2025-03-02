package ir.androidir.todoapp.ui.dialog.ui

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import ir.androidir.todoapp.R
import ir.androidir.todoapp.data.local.sharedPreferences.getAppTheme
import ir.androidir.todoapp.databinding.DialogThemeBinding
import ir.androidir.todoapp.domain.enums.Themes
import ir.androidir.todoapp.utils.ext.debugLog

class ThemeDialog(private val event: Themes.() -> Unit, context: Context) : AlertDialog(context) {
    private val binding = DialogThemeBinding.inflate(layoutInflater)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        setContentView(binding.root)

        val currentTheme = when (getAppTheme(context)) {
            Themes.Light -> R.id.radioLight
            Themes.Dark -> R.id.radioDark
            Themes.Default -> 0
        }
        binding.radioGroupTheme.check(currentTheme)

        binding.btnSelectTheme.setOnClickListener {
            when (binding.radioGroupTheme.checkedRadioButtonId) {
                binding.radioLight.id -> event(Themes.Light)
                binding.radioDark.id -> event(Themes.Dark)
            }
            dismiss()
        }
    }
}