package ir.androidir.todoapp.ui.databinding

import ir.androidir.todoapp.databinding.IncludeTaskRadioBinding
import ir.androidir.todoapp.domain.model.TaskInfo
import ir.androidir.todoapp.ui.viewManager.TaskRadioManager
import ir.androidir.todoapp.domain.enums.RadioState
import ir.androidir.todoapp.utils.ext.launchOnMain
import kotlinx.coroutines.CoroutineScope

fun IncludeTaskRadioBinding.setUpRadio(radioManager: TaskRadioManager) {
    radioManager.setUpRadio(this)

    this.layoutAll.setOnClickListener {
        radioManager.onItemChanged(
            RadioState.All
        )
    }
    this.layoutDoing.setOnClickListener {
        radioManager.onItemChanged(
            RadioState.Doing
        )
    }
    this.layoutDone.setOnClickListener {
        radioManager.onItemChanged(
            RadioState.Done
        )
    }
}

fun IncludeTaskRadioBinding.setUpReviewBoxes(info: TaskInfo, scope: CoroutineScope) =
    scope.launchOnMain {
        this@setUpReviewBoxes.txtAllCount.text = info.totalCount.toString()
        this@setUpReviewBoxes.txtDoingCount.text = info.doingCount.toString()
        this@setUpReviewBoxes.txtDoneCount.text = info.doneCount.toString()
    }
