package ir.androidir.todoapp.utils.ext

import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import ir.androidir.todoapp.R

fun Fragment.openAddBsh() = findNavController().navigate(R.id.addTaskBottomSheet)
