package ir.androidir.todoapp.ui.dialog.ui

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import ir.androidir.todoapp.databinding.DialogAppGuideBinding

class AppGuideDialog(context: Context) : AlertDialog(context) {
    private val binding = DialogAppGuideBinding.inflate(layoutInflater)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        setContentView(binding.root)
    }
}