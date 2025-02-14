package ir.androidir.todoapp.utils.ext

import androidx.lifecycle.MutableLiveData

fun <T> MutableLiveData<T>.refill() = this.postValue(this.value)
