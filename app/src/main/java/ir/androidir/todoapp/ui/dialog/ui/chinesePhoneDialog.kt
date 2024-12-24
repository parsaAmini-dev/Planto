package ir.androidir.todoapp.ui.dialog.ui

import android.content.Context
import android.view.LayoutInflater
import androidx.appcompat.app.AlertDialog
import ir.androidir.todoapp.R
import ir.androidir.todoapp.databinding.GuideChinesePhoneBinding

fun buildChinesePhoneDialog(
    context: Context,
    event: () -> Unit
) {
    val dialog = AlertDialog.Builder(context).create()
    val dialogBinding = GuideChinesePhoneBinding.inflate(LayoutInflater.from(context))

    dialog.setView(dialogBinding.root)
    dialog.window?.setBackgroundDrawableResource(R.drawable.dialog_corners)
    dialog.show()

    dialogBinding.btnCancel.setOnClickListener { dialog.dismiss() }
    dialogBinding.btnOk.setOnClickListener {
        dialog.dismiss()
        event()
    }
}
