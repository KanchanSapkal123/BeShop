package com.example.ecommerce.activities.home

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.example.ecommerce.adapter.homeadapter.SearchProductAdapter
import com.example.ecommerce.databinding.ActivitySearchBinding
import com.example.ecommerce.model.ProductModel

class SearchActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySearchBinding
    private lateinit var adapter: SearchProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySearchBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val productList = listOf(
            ProductModel("Kurti"),
            ProductModel("Saree"),
            ProductModel("Shoes"),
            ProductModel("T-Shirt"),
            ProductModel("Jeans"),
        )

        adapter = SearchProductAdapter(productList)

        binding.rvProducts.layoutManager = GridLayoutManager(this, 5)
        binding.rvProducts.adapter = adapter

        // Text change listener for custom search
        binding.etSearch.addTextChangedListener(object : TextWatcher {

            override fun afterTextChanged(s: Editable?) {
                adapter.filter(s.toString())

                // Clear icon visibility
                binding.btnClear.visibility =
                    if (s.isNullOrEmpty()) android.view.View.GONE
                    else android.view.View.VISIBLE
            }

            override fun beforeTextChanged(
                s: CharSequence?, start: Int, count: Int, after: Int
            ) {}

            override fun onTextChanged(
                s: CharSequence?, start: Int, before: Int, count: Int
            ) {}
        })

        // Clear search text
        binding.btnClear.setOnClickListener {
            binding.etSearch.text.clear()
        }
    }
}
