package ir.androidir.todoapp.ui.message

import android.view.View
import com.google.android.material.snackbar.Snackbar

interface ISnackBarService {
    fun showSimpleSnackBar(
        view: View,
        txt: String,
        length: Int = Snackbar.LENGTH_LONG,
        btn: Boolean = false,
        btnTxt: String = "",
        btnAction: () -> Unit = {}
    )
}