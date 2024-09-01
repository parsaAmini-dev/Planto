package ir.androidir.todoapp.utils.ext

fun String.safeSubstring(range: Int) :String =
    if (this.length >= range)
        this.substring(0, range)
    else
        this