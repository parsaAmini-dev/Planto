package ir.androidir.todoapp.domain.uimodel

data class UiTask(
    val id: Int? = null,
    val title: String,
    val body: String,
    val date: String? = null,
    val alarm: Boolean = false,
    val note: Boolean = false
)
