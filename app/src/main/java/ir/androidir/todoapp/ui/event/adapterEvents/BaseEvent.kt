package ir.androidir.todoapp.ui.event.adapterEvents

interface BaseEvent<T> {
    fun onClicked(item: T)
    fun onDelete(id: Int?) {}
}