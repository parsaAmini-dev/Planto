package ir.androidir.todoapp.domain.uimodel

data class UiCategory(
    val id: Int? = null,
    val name: String,
    val picId: Int,
    val picColor: Int,
    val tasksCount: Long,
)
