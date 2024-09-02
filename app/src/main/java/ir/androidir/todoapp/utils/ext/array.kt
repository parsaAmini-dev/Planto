package ir.androidir.todoapp.utils.ext

fun <T>List<T>.toArrayList(): ArrayList<T> = ArrayList(this)
fun <T>ArrayList<T>.toList(): List<T> = List(this.size) { this[it] }
