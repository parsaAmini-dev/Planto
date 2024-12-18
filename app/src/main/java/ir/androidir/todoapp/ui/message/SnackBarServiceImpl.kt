package ir.androidir.todoapp.ui.message

import android.view.View
import com.google.android.material.snackbar.Snackbar

class SnackBarServiceImpl : ISnackBarService {
    override fun showSimpleSnackBar(
        view: View,
        txt: String,
        length: Int,
        btn: Boolean,
        btnTxt: String,
        btnAction: () -> Unit
    ) {
        val snack = Snackbar.make(view, txt, length)
        if (btn) snack.setAction(btnTxt) {
            btnAction()
            snack.dismiss()
        }
        snack.show()
    }

}