package com.example.ecommerce.fragment.category

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.ecommerce.model.CategoryModel
import com.example.ecommerce.R
import com.example.ecommerce.adapter.category.CategoryAdapter

data class CategoryHeader(val title: String)

class CategoryPageFragment : Fragment() {

    companion object {
        fun newInstance(category: CategoryModel): CategoryPageFragment {
            val fragment = CategoryPageFragment()
            val bundle = Bundle()
            bundle.putParcelable("category_obj", category)
            fragment.arguments = bundle
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(R.layout.page_category, container, false)

        val recycler = view.findViewById<RecyclerView>(R.id.recyclerCategoryPage)

        val layoutManager = GridLayoutManager(requireContext(), 3)
        recycler.layoutManager = layoutManager

        val category = arguments?.getParcelable<CategoryModel>("category_obj")

        val list = getProductList(category?.name)

        val adapter = CategoryAdapter(list as List<CategoryModel>) { position ->
            // item click
        }

        recycler.adapter = adapter

        layoutManager.spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
            override fun getSpanSize(position: Int): Int {
                return when (list[position]) {
                    is CategoryHeader -> 3
                    else -> 1
                }
            }
        }


        return view
    }

    private fun getProductList(categoryName: String?): List<Any> {
        return when (categoryName) {

            "Women" -> listOf(
//                CategoryHeader("Women Section"),
                CategoryModel(R.drawable.sariredcolorlong, "Sarees"),
                CategoryModel(R.drawable.redcolorsari, "Sarees"),
                CategoryModel(R.drawable.embroideredsilksaree, "Sarees"),
                CategoryModel(R.drawable.pinksari, "Sarees"),
                CategoryModel(R.drawable.redcolorbeutifulsari, "Sarees"),
                CategoryModel(R.drawable.sari, "Sarees"),
                CategoryModel(R.drawable.redcolorsari, "Sarees"),
            )

            "Men" -> listOf(
//                CategoryHeader("Men Section"),
                CategoryModel(R.drawable.shirt_1, "Shoes"),
                CategoryModel(R.drawable.shirt_2, "Watches"),
                CategoryModel(R.drawable.shirt_5, "Shoes"),
                CategoryModel(R.drawable.shirt_8, "Watches"),
                CategoryModel(R.drawable.shirt_7, "Shoes"),
                CategoryModel(R.drawable.shirt_6, "Watches"),
                CategoryModel(R.drawable.pant_1, "Shoes"),
                CategoryModel(R.drawable.pant_2, "Watches"),
                CategoryModel(R.drawable.pant_4, "Shoes"),
                CategoryModel(R.drawable.pant_5, "Watches")
            )

            "Kids" -> listOf(
//                CategoryHeader("Kids Section"),
                CategoryModel(R.drawable.boy_1, "Lungi"),
                CategoryModel(R.drawable.boy_2, "Coat"),
                CategoryModel(R.drawable.boy_3, "Kurta"),
                CategoryModel(R.drawable.frok_4, "Frok"),
                CategoryModel(R.drawable.frok_3, "Frok"),
                CategoryModel(R.drawable.frok_4, "Frok"),
                CategoryModel(R.drawable.frok_5, "Frok"),
                CategoryModel(R.drawable.frok_6, "Frok"),
                CategoryModel(R.drawable.frok_7, "Frok"),
                CategoryModel(R.drawable.prince_frok, "Frok")
            )

            else -> emptyList()
        }
    }
}


