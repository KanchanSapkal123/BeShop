package com.example.ecommerce.adapter.category

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.ecommerce.fragment.category.CategoryPageFragment
import com.example.ecommerce.model.CategoryModel

class CategoryPagerAdapter(activity: FragmentActivity, private val categories: List<CategoryModel>) : FragmentStateAdapter(activity) {

    override fun getItemCount(): Int = categories.size

    override fun createFragment(position: Int): Fragment {
        return CategoryPageFragment.Companion.newInstance(categories[position])
    }
}