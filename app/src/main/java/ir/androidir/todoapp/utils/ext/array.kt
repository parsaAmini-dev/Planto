package ir.androidir.todoapp.utils.ext

import ir.androidir.todoapp.data.local.database.mapper.CategoryMapper.toUi
import ir.androidir.todoapp.data.local.database.mapper.NoteMapper.toUi
import ir.androidir.todoapp.data.local.database.mapper.TaskMapper.toUi
import ir.androidir.todoapp.data.local.database.model.CategoryModel
import ir.androidir.todoapp.data.local.database.model.NoteModel
import ir.androidir.todoapp.data.local.database.model.TaskModel
import ir.androidir.todoapp.domain.model.UiCategory
import ir.androidir.todoapp.domain.model.UiNote
import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.utils.simpleDate.SimpleDate

fun <T> List<T>.toArrayList(): ArrayList<T> = ArrayList(this)

fun <T> ArrayList<T>.toList(): List<T> = List(this.size) { this[it] }

fun List<TaskModel>.toUiTaskList(): List<UiTask> {
    val list = mutableListOf<UiTask>()
    this.forEach { list.add(it.toUi()) }
    return list
}

fun List<CategoryModel>.toUiCategoryList(): List<UiCategory> {
    val list = mutableListOf<UiCategory>()
    this.forEach { list.add(it.toUi()) }
    return list
}

fun List<NoteModel>.toUiNoteList(): List<UiNote> {
    val list = mutableListOf<UiNote>()
    this.forEach { list.add(it.toUi()) }
    return list
}

fun List<UiTask>.sortTasks(): List<UiTask> = this.sortedBy {
    it.isMarked
//    it.date
}.reversed().toArrayList()

fun List<UiTask>.filterCategory(filter: UiCategory?): List<UiTask> = if (filter.isNotNull()) {
    val lst = arrayListOf<UiTask>()
    this.forEach { if (it.categoryId == filter?.id) lst.add(it) }
    lst
} else this

fun List<UiTask>.filterDate(date: SimpleDate?): List<UiTask> = if (date.isNotNull()) {
    val lst = arrayListOf<UiTask>()
    this.forEach { if (it.date == date) lst.add(it) }
    lst
} else this
