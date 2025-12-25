package com.example.ecommerce.fragment.tabfragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.viewpager2.widget.ViewPager2
import com.example.ecommerce.R
import com.example.ecommerce.adapter.category.CategoryListAdapter
import com.example.ecommerce.adapter.category.CategoryPagerAdapter
import com.example.ecommerce.databinding.FragmentCategoryBinding
import com.example.ecommerce.model.CategoryModel

class CategoryFragment : Fragment() {

    private var _binding: FragmentCategoryBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: CategoryListAdapter
    private val categories = listOf(
        CategoryModel(R.drawable.yellowsari, "Women"),
        CategoryModel(R.drawable.shirt_7, "Men"),
        CategoryModel(R.drawable.boy_3, "Kids"),
    )


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCategoryBinding.inflate(inflater, container, false)

        setupRecyclerView()
        setupViewPager()
        syncViewPagerWithRecycler()

        return binding.root
    }

    private fun setupViewPager() {
        binding.viewPagerCategories.orientation = ViewPager2.ORIENTATION_VERTICAL
        binding.viewPagerCategories.adapter =
            CategoryPagerAdapter(requireActivity(), categories)
    }

    private fun setupRecyclerView() {
        adapter = CategoryListAdapter(categories) { pos ->
            binding.viewPagerCategories.currentItem = pos
        }

        binding.rvCategories.apply {
            layoutManager =
                LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
            adapter = this@CategoryFragment.adapter
        }
    }

    private fun syncViewPagerWithRecycler() {
        binding.viewPagerCategories.registerOnPageChangeCallback(
            object : ViewPager2.OnPageChangeCallback() {
                override fun onPageSelected(position: Int) {
                    adapter.select(position)
                    binding.rvCategories.smoothScrollToPosition(position)
                }
            }
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}