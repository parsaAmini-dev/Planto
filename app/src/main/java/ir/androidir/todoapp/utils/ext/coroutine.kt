package ir.androidir.todoapp.utils.ext

import androidx.annotation.MainThread
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

fun CoroutineScope.launchOnIO(block: suspend CoroutineScope.() -> Unit) =
    this.launch(Dispatchers.IO) { block.invoke(this) }

@MainThread
fun CoroutineScope.launchOnMain(block: suspend CoroutineScope.() -> Unit) =
    this.launch(Dispatchers.Main) { block.invoke(this) }