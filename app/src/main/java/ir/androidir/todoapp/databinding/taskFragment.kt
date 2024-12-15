package ir.androidir.todoapp.databinding

import android.widget.TextView

fun FragmentTaskBinding.isTitleEmpty(): Boolean = this.edtTitle.text.isEmpty()
