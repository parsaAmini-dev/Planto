package ir.androidir.todoapp.ui.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import ir.androidir.todoapp.R
import ir.androidir.todoapp.data.local.localDatabase.mapper.TaskMapper
import ir.androidir.todoapp.data.local.localDatabase.mapper.TaskMapper.toUiTask
import ir.androidir.todoapp.data.local.localDatabase.model.TaskModel
import ir.androidir.todoapp.databinding.FragmentMainBinding
import java.util.Calendar
import java.util.Date

class MainFragment :Fragment() {
    private lateinit var binding: FragmentMainBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentMainBinding.inflate(layoutInflater)
        return binding.root
    }
}