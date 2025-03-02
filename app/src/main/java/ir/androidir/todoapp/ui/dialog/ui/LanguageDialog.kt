package ir.androidir.todoapp.ui.dialog.ui

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import ir.androidir.todoapp.R
import ir.androidir.todoapp.data.local.sharedPreferences.getLocaleLanguage
import ir.androidir.todoapp.databinding.DialogLanguageBinding
import ir.androidir.todoapp.domain.enums.Language

class LanguageDialog(private val event: Language.() -> Unit, context: Context) :
    AlertDialog(context) {
    private val binding = DialogLanguageBinding.inflate(layoutInflater)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        setContentView(binding.root)

        val currentLanguage = when (getLocaleLanguage(context)) {
            Language.En -> R.id.radioEnglish
            Language.Fa -> R.id.radioPersian
        }
        binding.radioGroupLanguage.check(currentLanguage)

        binding.btnSelectLanguage.setOnClickListener {
            when (binding.radioGroupLanguage.checkedRadioButtonId) {
                binding.radioPersian.id -> event(Language.Fa)
                binding.radioEnglish.id -> event(Language.En)
            }
            dismiss()
        }
    }
}