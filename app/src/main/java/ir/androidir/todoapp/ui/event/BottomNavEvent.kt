package ir.androidir.todoapp.ui.event

import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.navigation.NavController
import ir.androidir.todoapp.R
import ir.androidir.todoapp.domain.enums.BottomNavFragment

object BottomNavEvent {
    private val _fragment = MutableLiveData(BottomNavFragment.Tasks)
    private val _navigationEnabled = MutableLiveData(true)
    val navigationEnabled :LiveData<Boolean> get() = _navigationEnabled

    fun newFragmentLoaded(fragment: BottomNavFragment) = _fragment.postValue(fragment)

    fun setupEvent(
        controller: NavController,
        fragment: BottomNavFragment,
        lifecycle: LifecycleOwner
    ) {
        navigationEnabled(true)
        _fragment.observe(lifecycle) {
            if (it != fragment) {
                controller.apply {
                    when (it ?: BottomNavFragment.Tasks) {
                        BottomNavFragment.Tasks -> this.navigate(R.id.tasksFragment)
                        BottomNavFragment.Calendar -> this.navigate(R.id.calenderFragment)
                        BottomNavFragment.Categories -> this.navigate(R.id.categoryFragment)
                    }
                }
            }
        }
    }

    fun navigationEnabled(value: Boolean) = _navigationEnabled.postValue(value)
}