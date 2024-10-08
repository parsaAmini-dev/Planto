package ir.androidir.todoapp.utils.ext

import androidx.lifecycle.Lifecycle
import androidx.lifecycle.flowWithLifecycle
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext

fun CoroutineScope.launchOnIO(block: suspend CoroutineScope.() -> Unit) =
    this.launch(Dispatchers.IO) { block.invoke(this) }

fun CoroutineScope.launchOnMain(block: suspend CoroutineScope.() -> Unit) =
    this.launch(Dispatchers.Main) { block.invoke(this) }

fun <T> Flow<T>.flowWithStateCreated(lifecycle: Lifecycle) =
    flowWithLifecycle(lifecycle, Lifecycle.State.CREATED)
