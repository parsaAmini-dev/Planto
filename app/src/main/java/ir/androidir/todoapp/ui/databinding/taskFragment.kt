package ir.androidir.todoapp.ui.databinding

import android.widget.TextView
import ir.androidir.todoapp.databinding.FragmentTaskBinding

fun FragmentTaskBinding.isTitleEmpty(): Boolean = this.edtTitle.text.isEmpty()
