package ir.androidir.todoapp.ui.category.bsh

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import ir.androidir.todoapp.databinding.FragmentPickColorBinding
import ir.androidir.todoapp.ui.adapter.recyclers.ColorAdapter
import ir.androidir.todoapp.ui.category.CategoryViewModel
import ir.androidir.todoapp.ui.event.adapterEvents.ColorEvent
import ir.androidir.todoapp.utils.ext.views.setMyAdapter
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class PickColorBottomSheet : BottomSheetDialogFragment(), ColorEvent {
    private lateinit var binding: FragmentPickColorBinding
    private val categoryViewModel: CategoryViewModel by activityViewModel()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentPickColorBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        initAdapter()
    }

    private fun initAdapter() {
        val adapter = ColorAdapter(this)
        binding.root.setMyAdapter(
            adapter,
            GridLayoutManager(requireContext(), 5, RecyclerView.VERTICAL, false)
        )
    }

    override fun onClicked(item: Int) {
        categoryViewModel.pickColor(item)
        dismiss()
    }

}