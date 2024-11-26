package ir.androidir.todoapp.ui.calender

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import ir.androidir.todoapp.R
import ir.androidir.todoapp.domain.enums.BottomNavFragment
import ir.androidir.todoapp.domain.enums.BottomNavFragment.Calender
import ir.androidir.todoapp.domain.event.BottomNavEvent

class CalenderFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_calender, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        BottomNavEvent.setupEvent(findNavController(), Calender, viewLifecycleOwner)
    }
}