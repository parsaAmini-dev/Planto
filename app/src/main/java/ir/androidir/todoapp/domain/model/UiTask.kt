package ir.androidir.todoapp.domain.model

import ir.androidir.todoapp.utils.simpleDate.SimpleDate
import ir.androidir.todoapp.utils.simpleDate.now

data class UiTask(
    var id: Int = -1,
    var isDone: Boolean = false,
    var title: String ="",
    var category: String? = null,
    var categoryId: Int = -1,
    var date: SimpleDate = now,
    var alarm: Boolean = false,
    var note: Boolean = false,
    var isMarked: Boolean = false
)
