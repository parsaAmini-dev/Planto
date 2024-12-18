package ir.androidir.todoapp.ui.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import ir.androidir.todoapp.R
import ir.androidir.todoapp.domain.enums.BottomNavFragment.Profile
import ir.androidir.todoapp.ui.event.BottomNavEvent

class ProfileFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        BottomNavEvent.navigationEnabled(true)     //BottomNav should be visible in this fragment

        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_category, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        BottomNavEvent.setupEvent(findNavController(), Profile, viewLifecycleOwner)
    }
}