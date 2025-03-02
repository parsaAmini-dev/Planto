package ir.androidir.todoapp.ui.dialog.ui

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import ir.androidir.todoapp.databinding.DialogAboutCreatorBinding

class AboutCreatorDialog(context: Context) : AlertDialog(context) {
    private val binding = DialogAboutCreatorBinding.inflate(layoutInflater)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        setContentView(binding.root)

        binding.btnOk2.setOnClickListener { dismiss() }
    }
}