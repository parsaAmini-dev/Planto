package ir.androidir.todoapp.utils.ext.views

import android.widget.TextView
import androidx.core.content.ContextCompat
import ir.androidir.todoapp.R
import ir.androidir.todoapp.databinding.FragmentTaskBinding

fun TextView.setTextColorCompat(color: Int) =
    this.setTextColor(ContextCompat.getColor(this.context, color))
fun TextView.setNone() = context.getString(R.string.none).also { this.text = it }
