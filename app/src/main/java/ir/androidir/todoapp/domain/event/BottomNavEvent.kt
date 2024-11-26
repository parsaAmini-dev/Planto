package ir.androidir.todoapp.domain.event

import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.MutableLiveData
import androidx.navigation.NavController
import ir.androidir.todoapp.R
import ir.androidir.todoapp.domain.enums.BottomNavFragment

object BottomNavEvent {
    private val _fragment = MutableLiveData(BottomNavFragment.Tasks)

    fun newFragmentLoaded(fragment: BottomNavFragment) = _fragment.postValue(fragment)

    fun setupEvent(
        controller: NavController,
        fragment: BottomNavFragment,
        lifecycle: LifecycleOwner
    ) {
        _fragment.observe(lifecycle) {
            if (it != fragment) {
                controller.apply {
                    when (it ?: BottomNavFragment.Tasks) {
                        BottomNavFragment.Tasks -> this.navigate(R.id.tasksFragment)
                        BottomNavFragment.Calender -> this.navigate(R.id.calenderFragment)
                        BottomNavFragment.Profile -> this.navigate(R.id.profileFragment)
                    }
                }
            }
        }
    }
}