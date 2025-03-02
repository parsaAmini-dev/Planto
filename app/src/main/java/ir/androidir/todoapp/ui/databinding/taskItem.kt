package ir.androidir.todoapp.ui.databinding

import android.annotation.SuppressLint
import android.graphics.Paint
import ir.androidir.todoapp.R
import ir.androidir.todoapp.databinding.ItemTaskBinding
import ir.androidir.todoapp.utils.ext.views.isGone
import ir.androidir.todoapp.utils.ext.views.setColorCompat
import ir.androidir.todoapp.utils.ext.views.setTextColorCompat
import ir.androidir.todoapp.utils.simpleDate.SimpleDate

private val uncheckedMarkedColor = R.color.md_theme_primary
private val uncheckedUnMarkedColor = R.color.md_theme_onSurface
private val checkedBookmarkColor = R.color.checked_box

fun ItemTaskBinding.isNoteAvailable(value: Boolean) {
    this.imgNote.isGone(!value)
//    this.dividerNote.isGone(!value)
}

@SuppressLint("SetTextI18n")
fun ItemTaskBinding.setTime(date: SimpleDate) {
    val day = date.day
    val month = date.month
    val year = date.year

    this.txtDueDate.text = "$day/$month/$year"
}

fun ItemTaskBinding.isMarked(value: Boolean, checked:Boolean) = this.imgBookmark.setImageResource(
    if (value) {
        this.imgBookmark.setColorCompat(if (checked) checkedBookmarkColor else uncheckedMarkedColor)
        R.drawable.ic_checked_bookmark
    } else {
        this.imgBookmark.setColorCompat(if (checked) checkedBookmarkColor else uncheckedUnMarkedColor)
        R.drawable.ic_bookmark
    }
)

fun ItemTaskBinding.setCheckedState(isChecked: Boolean, isMarked: Boolean) {
    if (isChecked) itemIsDone(this) else itemIsDoing(this, isMarked)
}

fun itemIsDone(item: ItemTaskBinding) {
    item.txtName.setTextColorCompat(R.color.checked_box)
    item.txtCategory.setTextColorCompat(R.color.checked_box)
    item.txtDueDate.setTextColorCompat(R.color.checked_box)
    item.txtName.paintFlags = item.txtName.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG

    item.imgBookmark.setColorCompat(checkedBookmarkColor)
}

fun itemIsDoing(item: ItemTaskBinding, isMarked: Boolean) {
    item.txtName.setTextColorCompat(R.color.md_theme_onSurface)
    item.txtCategory.setTextColorCompat(R.color.md_theme_onSurface)
    item.txtDueDate.setTextColorCompat(R.color.md_theme_onSurface)
    item.txtName.paintFlags = 0

    if (isMarked) item.imgBookmark.setColorCompat(uncheckedMarkedColor)
    else item.imgBookmark.setColorCompat(uncheckedUnMarkedColor)
}