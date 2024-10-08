package ir.androidir.todoapp.utils.ext

import android.content.Context
import android.view.LayoutInflater
import androidx.appcompat.app.AlertDialog
import ir.androidir.todoapp.R
import ir.androidir.todoapp.databinding.SimpleDialogBinding

fun AlertDialog.Builder.buildSimpleDialog(
    context: Context,
    title: String = context.getString(R.string.delete_task),
    onOk: () -> Unit
) {
    val dialog = AlertDialog.Builder(context).create()
    val dialogBinding = SimpleDialogBinding.inflate(LayoutInflater.from(context))

    dialogBinding.title.text = title

    dialog.setView(dialogBinding.root)
    dialog.show()

    dialogBinding.btnCancel.setOnClickListener { dialog.dismiss() }
    dialogBinding.btnOk.setOnClickListener {
        dialog.dismiss()
        onOk()
    }
}