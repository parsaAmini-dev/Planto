package ir.androidir.todoapp.ui.dialog.ui

import android.content.Context
import androidx.appcompat.app.AlertDialog
import ir.androidir.todoapp.R

fun buildSimpleDialog(
    context: Context,
    message: String = context.getString(R.string.delete_task),
    onOk: () -> Unit
) {
    val builder = AlertDialog.Builder(context)
        .setMessage(message)
        .setPositiveButton(context.getString(R.string.ok)) { dialog, _ ->
            dialog.dismiss()
            onOk()
        }
        .setCancelable(true)
        .setNegativeButton(context.getString(R.string.cancel)) { dialog, _ -> dialog.dismiss() }
    val dialog = builder.create()
    dialog.window?.setBackgroundDrawableResource(R.drawable.dialog_corners)
    dialog.show()
}
