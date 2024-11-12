package ir.androidir.todoapp.utils.ext.views

import android.widget.TextView
import androidx.core.content.ContextCompat

fun TextView.setTextColorCompat(color: Int) =
    this.setTextColor(ContextCompat.getColor(this.context, color))
