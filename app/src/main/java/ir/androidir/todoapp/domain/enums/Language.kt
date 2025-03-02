package ir.androidir.todoapp.domain.enums

enum class Language {
    En, Fa;

    override fun toString(): String = when (this) {
        En -> "en"
        Fa -> "fa"
    }
}