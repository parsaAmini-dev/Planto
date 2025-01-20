package ir.androidir.todoapp.ui.category.bsh

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import ir.androidir.todoapp.R
import ir.androidir.todoapp.data.local.database.model.CategoryModel
import ir.androidir.todoapp.databinding.FragmentAddCategoryBinding
import ir.androidir.todoapp.ui.category.CategoryViewModel
import ir.androidir.todoapp.utils.ext.launchOnIO
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class AddCategoryBottomSheet : BottomSheetDialogFragment() {
    private lateinit var binding: FragmentAddCategoryBinding
    private val categoryViewModel: CategoryViewModel by activityViewModel()
    private var categoryColor = R.color.md_theme_primary

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentAddCategoryBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.edtName.requestFocus()

        clickEvents()
    }

    private fun clickEvents() {
        binding.colorLayout.root.setOnClickListener { pickColor() }
        binding.fabAdd.setOnClickListener { addCategory() }
    }

    private fun pickColor() {
        findNavController().navigate(R.id.action_addCategoryFragment_to_pickColorBottomSheet)

        categoryViewModel.onPickColor.observe(viewLifecycleOwner) {
            updateCategoryColor(it)
        }
    }

    private fun updateCategoryColor(color: Int) = if (color != 0) {
        categoryColor = color

        binding.colorLayout.color.setCardBackgroundColor(
            ContextCompat.getColor(
                requireContext(),
                color
            )
        )
    } else {
    }

    private fun addCategory() {
        lifecycleScope.launchOnIO { categoryViewModel.addCategory(makeCategory()) }

        categoryViewModel.triggerRefresh()
        dismiss()
    }

    private fun makeCategory(): CategoryModel = CategoryModel(
        name = binding.edtName.text.toString(),
        picColor = categoryColor
    )
}
