package ir.androidir.todoapp.databinding

import androidx.lifecycle.LiveData
import ir.androidir.todoapp.R
import ir.androidir.todoapp.data.local.datastore.getTaskLayouts
import ir.androidir.todoapp.data.local.datastore.putTasksLayouts
import ir.androidir.todoapp.domain.enums.RadioState
import ir.androidir.todoapp.domain.enums.RadioState.All
import ir.androidir.todoapp.domain.enums.RadioState.Doing
import ir.androidir.todoapp.domain.enums.RadioState.Done
import ir.androidir.todoapp.domain.enums.TaskLayouts
import ir.androidir.todoapp.domain.enums.TaskLayouts.DoneTasks
import ir.androidir.todoapp.domain.enums.TaskLayouts.Future
import ir.androidir.todoapp.domain.enums.TaskLayouts.Past
import ir.androidir.todoapp.domain.enums.TaskLayouts.Today
import ir.androidir.todoapp.domain.enums.TaskTime
import ir.androidir.todoapp.domain.mapper.TaskLayoutsMapper
import ir.androidir.todoapp.utils.constatns.TASK_LAYOUTS_PREFERENCES
import ir.androidir.todoapp.utils.ext.debugLog
import ir.androidir.todoapp.utils.ext.isEmpty
import ir.androidir.todoapp.utils.ext.isGone
import ir.androidir.todoapp.utils.ext.launchOnIO
import ir.androidir.todoapp.utils.ext.launchOnMain
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.collectLatest

fun TaskRecyclersBinding.setAdapterVisibility(
    visibility: Map<TaskTime, Boolean>,
    doneVisibility: LiveData<Boolean>
) {
    debugLog("adapter visibilits $visibility")

    this.layoutToday.isGone(!visibility[TaskTime.Present]!!)
    this.layoutFuture.isGone(!visibility[TaskTime.Future]!!)
    this.layoutPast.isGone(!visibility[TaskTime.Past]!!)

    doneVisibility.observeForever {
        this.layoutDone.isGone(!it)
    }
}

fun TaskRecyclersBinding.updateState(state: RadioState) {
    when (state) {
        Doing -> {
            this.layoutDone.isGone(true)

            this.layoutToday.isGone(this.recyclerToday.isEmpty())
            this.layoutFuture.isGone(this.recyclerFuture.isEmpty())
            this.layoutPast.isGone(this.recyclerPast.isEmpty())
        }

        Done -> {
            this.layoutDone.isGone(this.recyclerDone.isEmpty())

            this.layoutToday.isGone(true)
            this.layoutFuture.isGone(true)
            this.layoutPast.isGone(true)
        }

        All -> {
            this.layoutDone.isGone(this.recyclerDone.isEmpty())

            this.layoutToday.isGone(this.recyclerToday.isEmpty())
            this.layoutFuture.isGone(this.recyclerFuture.isEmpty())
            this.layoutPast.isGone(this.recyclerPast.isEmpty())
        }
    }
}


fun TaskRecyclersBinding.setShrinkExpand(scope: CoroutineScope) {
    scope.launchOnIO {
        val layoutValues = getTaskLayouts(this@setShrinkExpand.root.context)
        layoutValues.collectLatest {
            val value = TaskLayoutsMapper.fromDataStore(it[TASK_LAYOUTS_PREFERENCES] ?: "")

            // set old values =>
            value.forEach { item ->
                if (item.value) expandItem(item.key) else shrinkItem(item.key)
            }


            // set click events =>
            launchOnMain {
                this@setShrinkExpand.txtLayoutToday.setOnClickListener {
                    if (value[Today] == true) shrinkItem(Today)
                    else expandItem(Today)

                    value[Today] = !value[Today]!!

                    putTasksLayouts(this@setShrinkExpand.root.context, value, scope)
                }

                this@setShrinkExpand.txtLayoutPast.setOnClickListener {
                    if (value[Past] == true) shrinkItem(Past)
                    else expandItem(Past)

                    value[Past] = !value[Past]!!

                    putTasksLayouts(this@setShrinkExpand.root.context, value, scope)
                }

                this@setShrinkExpand.txtLayoutFuture.setOnClickListener {
                    if (value[Future] == true) shrinkItem(Future)
                    else expandItem(Future)

                    value[Future] = !value[Future]!!

                    putTasksLayouts(this@setShrinkExpand.root.context, value, scope)
                }

                this@setShrinkExpand.txtLayoutDone.setOnClickListener {
                    if (value[DoneTasks] == true) shrinkItem(DoneTasks)
                    else expandItem(DoneTasks)

                    value[DoneTasks] = !value[DoneTasks]!!

                    putTasksLayouts(this@setShrinkExpand.root.context, value, scope)
                }
            }
        }
    }


}

fun TaskRecyclersBinding.shrinkItem(layouts: TaskLayouts) = when (layouts) {
    Today -> {
        this.recyclerToday.isGone(true)
        this.flashToday.setImageResource(R.drawable.ic_flash_up)
    }

    Past -> {
        this.recyclerPast.isGone(true)
        this.flashPast.setImageResource(R.drawable.ic_flash_up)
    }

    Future -> {
        this.recyclerFuture.isGone(true)
        this.flashFuture.setImageResource(R.drawable.ic_flash_up)
    }

    DoneTasks -> {
        this.recyclerDone.isGone(true)
        this.flashDone.setImageResource(R.drawable.ic_flash_up)
    }
}

fun TaskRecyclersBinding.expandItem(layouts: TaskLayouts) = when (layouts) {
    Today -> {
        this.recyclerToday.isGone(false)
        this.flashToday.setImageResource(R.drawable.ic_flash_down)
    }

    Past -> {
        this.recyclerPast.isGone(false)
        this.flashPast.setImageResource(R.drawable.ic_flash_down)
    }

    Future -> {
        this.recyclerFuture.isGone(false)
        this.flashFuture.setImageResource(R.drawable.ic_flash_down)
    }

    DoneTasks -> {
        this.recyclerDone.isGone(false)
        this.flashDone.setImageResource(R.drawable.ic_flash_down)
    }
}