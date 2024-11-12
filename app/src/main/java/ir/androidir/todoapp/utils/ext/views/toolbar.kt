package ir.androidir.todoapp.utils.ext.views

import androidx.appcompat.widget.Toolbar
import androidx.core.content.ContextCompat

fun Toolbar.setHomeButton(block: () -> Unit) {
    navigationIcon = ContextCompat.getDrawable(
        context,
        androidx.appcompat.R.drawable.abc_ic_ab_back_material
    )
    this.setNavigationOnClickListener { block() }
}