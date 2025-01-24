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
import ir.androidir.todoapp.utils.ext.debugLog
import ir.androidir.todoapp.utils.ext.launchOnIO
import ir.androidir.todoapp.utils.ext.launchOnMain
import ir.androidir.todoapp.utils.ext.views.setImage
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class AddCategoryBottomSheet : BottomSheetDialogFragment() {
    private lateinit var binding: FragmentAddCategoryBinding
    private val categoryViewModel: CategoryViewModel by activityViewModel()
    private var categoryColor = R.color.md_theme_primary
    private var isUpdate = false
    private var updateId = -1
    private var thisCategory = CategoryModel()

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


        isUpdateMode()
        setUi()
        clickEvents()

        debugLog("category = $thisCategory")
    }

    private fun isUpdateMode() {
        val updateIdArg = AddCategoryBottomSheetArgs.fromBundle(requireArguments()).updateId
        updateId = updateIdArg
        isUpdate = updateIdArg > 0

        debugLog("update id = $updateId  isUpdate = $isUpdate")
        if (isUpdate) getCategoryItem()
    }

    private fun getCategoryItem() = lifecycleScope.launchOnIO {
        val category = categoryViewModel.getCategory(updateId)
        launchOnMain {
            thisCategory = category
            categoryColor = thisCategory.picColor
            setUi()
        }
    }

    private fun setUi() {
        binding.colorLayout.color.setCardBackgroundColor(
            ContextCompat.getColor(
                requireContext(), categoryColor
            )
        )

        if (isUpdate) {
            binding.fabAdd.setImage(R.drawable.ic_update)
            binding.edtName.setText(thisCategory.name)
        }
    }

    private fun clickEvents() {
        binding.colorLayout.root.setOnClickListener { pickColor() }
        binding.fabAdd.setOnClickListener {
            if (isUpdate) updateCategory()
            else addCategory()
        }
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

    private fun updateCategory() {
        lifecycleScope.launchOnIO {
            categoryViewModel.updateCategory(makeCategory())

        }

        categoryViewModel.triggerRefresh()
        dismiss()
    }

    private fun makeCategory(): CategoryModel = if (isUpdate) thisCategory.apply {
        name = binding.edtName.text.toString()
        picColor = categoryColor
    }
    else CategoryModel(
        name = binding.edtName.text.toString(), picColor = categoryColor
    )
}
