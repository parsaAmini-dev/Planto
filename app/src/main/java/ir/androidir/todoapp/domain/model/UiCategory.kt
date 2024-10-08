package ir.androidir.todoapp.domain.model

data class UiCategory(
    val id: Int? = null,
    val name: String = "",
    val picId: Int = 0,
    val picColor: Int = 0,
    val tasksCount: Long = 0,
)
