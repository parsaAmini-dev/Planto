package ir.androidir.todoapp.ui.dialog.ui

import android.content.Context
import android.view.LayoutInflater
import androidx.appcompat.app.AlertDialog
import ir.androidir.todoapp.R

fun buildChinesePhoneDialog(
    context: Context,
    event: () -> Unit
) {
    val builder = AlertDialog.Builder(context)
        .setMessage(context.getString(R.string.chinese_phone_guide))
        .setPositiveButton(context.getString(R.string.open_setting)) { dialog, _ ->
            dialog.dismiss()
            event()
        }
        .setCancelable(true)
        .setNegativeButton(context.getString(R.string.cancel)) { dialog, _ -> dialog.dismiss() }
    val dialog = builder.create()
    dialog.window?.setBackgroundDrawableResource(R.drawable.dialog_corners)
    dialog.show()
}
