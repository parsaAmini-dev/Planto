package ir.androidir.todoapp.ui.base.event

interface BaseRecyclerEvent<T> : BaseClickEvent<T> {
    fun onDelete(id: Int) {}
}