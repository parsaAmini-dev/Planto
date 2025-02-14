package ir.androidir.todoapp.ui.base.event

interface BaseClickEvent<T> {
    fun onClicked(item: T)
}