package ir.androidir.todoapp.domain.enums

enum class Themes {
    Light,Dark,Default;

    override fun toString(): String = when(this) {
        Light -> "light"
        Dark -> "dark"
        Default -> "default"
    }
}
