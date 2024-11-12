package ir.androidir.todoapp.ui.component

import android.view.View
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import ir.androidir.todoapp.R
import ir.androidir.todoapp.databinding.IncludeTaskRadioBinding
import ir.androidir.todoapp.domain.enums.RadioState
import ir.androidir.todoapp.domain.enums.RadioState.All
import ir.androidir.todoapp.domain.enums.RadioState.Companion.getOpposites
import ir.androidir.todoapp.domain.enums.RadioState.Doing
import ir.androidir.todoapp.domain.enums.RadioState.Done
import ir.androidir.todoapp.utils.ext.debugLog
import ir.androidir.todoapp.utils.ext.isNotNull
import ir.androidir.todoapp.utils.ext.views.setTextColorCompat

object TaskRadioManager {
    private var checkedItem = All
        set(value) {
            field = value
            _onItemChangeListener.value = value
        }
    private val _onItemChangeListener = MutableLiveData(checkedItem)
    val onItemChangeListener: LiveData<RadioState> get() = _onItemChangeListener

    private var layout: IncludeTaskRadioBinding? = null
    private val txtChecked = R.color.md_theme_onPrimary
    private val txtUnchecked = R.color.md_theme_inverseSurface
    private val backgroundChecked = R.drawable.radio_button_checked
    private val backgroundUnchecked = R.drawable.radio_button_unchecked

    private val layouts: Map<RadioState, Array<View>>
        get() = if (layout.isNotNull())
            mapOf(
                Pair(
                    Doing,
                    arrayOf(layout!!.layoutDoing, layout!!.txtDoing, layout!!.txtDoingCount)
                ),
                Pair(
                    Done,
                    arrayOf(layout!!.layoutDone, layout!!.txtDone, layout!!.txtDoneCount)
                ),
                Pair(
                    All,
                    arrayOf(layout!!.layoutAll, layout!!.txtAll, layout!!.txtAllCount)
                ),
            ) else mapOf()

    fun setUpRadio(radio: IncludeTaskRadioBinding) { layout = radio }

    fun onItemChanged(state: RadioState) {
        // uncheck other items
        val oppositeOptions = state.getOpposites()
        oppositeOptions.forEach { uncheckItem(it) }


        // check clicked item
        checkItem(state)
        checkedItem = state
    }

    fun checkItem(state: RadioState) {
        val background = layouts[state]!![0] as ConstraintLayout
        val txt1 = layouts[state]!![1] as TextView
        val txt2 = layouts[state]!![2] as TextView


        background.setBackgroundResource(backgroundChecked)
        txt1.setTextColorCompat(txtChecked)
        txt2.setTextColorCompat(txtChecked)
    }

    private fun uncheckItem(state: RadioState) {
        val background = layouts[state]!![0] as ConstraintLayout
        val txt1 = layouts[state]!![1] as TextView
        val txt2 = layouts[state]!![2] as TextView

        background.setBackgroundResource(backgroundUnchecked)
        txt1.setTextColorCompat(txtUnchecked)
        txt2.setTextColorCompat(txtUnchecked)
    }
}