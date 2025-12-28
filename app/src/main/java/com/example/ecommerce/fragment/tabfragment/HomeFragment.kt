package com.example.ecommerce.fragment.tabfragment

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.example.ecommerce.R
import com.example.ecommerce.activities.home.ProductDetailsActivity
import com.example.ecommerce.activities.home.ViewAllRelatedProduct
import com.example.ecommerce.adapter.homeadapter.DetailAdapter
import com.example.ecommerce.databinding.FragmentHomeBinding
import com.example.ecommerce.model.Product

class HomeFragment : Fragment() {


    private lateinit var binding: FragmentHomeBinding
    private lateinit var trendingList: ArrayList<Product>
    private lateinit var trendingAdapter: DetailAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initTrendingList()
        setupTrendingRecycler()
        setupCategoryClicks()
    }

    private fun initTrendingList() {
        trendingList = arrayListOf(
            Product(R.drawable.smartwatch, "Smart Watch", "₹899"),
            Product(R.drawable.smartwatch, "Smart Band", "₹499"),
            Product(R.drawable.smartwatch, "Earbuds", "₹1299"),
            Product(R.drawable.smartwatch, "Headphone", "₹699"),
            Product(R.drawable.smartwatch, "Smart Watch", "₹899"),
            Product(R.drawable.smartwatch, "Smart Band", "₹499"),
            Product(R.drawable.smartwatch, "Earbuds", "₹1299"),
            Product(R.drawable.smartwatch, "Headphone", "₹699")
        )
    }

    private fun setupTrendingRecycler() {
        trendingAdapter = DetailAdapter(trendingList) { product ->
            openProductDetails(product)
        }

        binding.rvTrending.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.rvTrending.adapter = trendingAdapter
    }

    private fun setupCategoryClicks() {
        binding.catSmartWatch.setOnClickListener {
            openRelatedProduct("SmartWatch")
        }

        binding.catMakeup.setOnClickListener {
            openRelatedProduct("MakeUp")
        }

        binding.catSari.setOnClickListener {
            openRelatedProduct("Sari")
        }

        binding.catShoes.setOnClickListener {
            openRelatedProduct("Shoes")
        }
    }

    private fun openProductDetails(product: Product) {
        val intent = Intent(requireContext(), ProductDetailsActivity::class.java)
        intent.putExtra("IMAGE", product.image)
        intent.putExtra("TITLE", product.title)
        intent.putExtra("PRICE", product.price)
        startActivity(intent)
    }

    private fun openRelatedProduct(category: String) {
        val intent = Intent(requireContext(), ViewAllRelatedProduct::class.java)
        intent.putExtra("CATEGORY_NAME", category)
        startActivity(intent)
    }
}
