package ir.androidir.todoapp.utils.ext.views

import android.widget.ImageView
import androidx.core.content.ContextCompat
import ir.androidir.todoapp.utils.ext.errorLog

fun ImageView.setColorCompat(id: Int) = try {
    this.setColorFilter(ContextCompat.getColor(this.context, id))
} catch (_: Exception) {
    errorLog("Couldn't load the color id : $id")
}

fun ImageView.setImage(id: Int) = try {
    this.setImageResource(id)
} catch (_: Exception) {
    errorLog("Couldn't load the image id : $id")
}
