package ir.androidir.todoapp.ui.category.dialog

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import ir.androidir.todoapp.databinding.DialogCategoryOnClickBinding
import ir.androidir.todoapp.ui.event.dialogEvents.CategoryOnClickEvent

class CategoryOnClickDialog(private val event: CategoryOnClickEvent, context: Context)
    : AlertDialog(context) {
    private val binding = DialogCategoryOnClickBinding.inflate(layoutInflater)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        setContentView(binding.root)

        binding.txtUpdate.setOnClickListener {
            event.onClicked(true)
            dismiss()
        }
        binding.txtSeeTasks.setOnClickListener {
            event.onClicked(false)
            dismiss()
        }
    }
}