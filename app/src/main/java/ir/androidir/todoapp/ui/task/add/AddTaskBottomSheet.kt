package ir.androidir.todoapp.ui.task.add

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import ir.androidir.todoapp.databinding.FragmentAddTaskBinding
import ir.androidir.todoapp.databinding.FragmentTaskBinding

class AddTaskBottomSheet :BottomSheetDialogFragment() {
    private lateinit var binding: FragmentAddTaskBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentAddTaskBinding.inflate(layoutInflater)
        return binding.root
    }
}