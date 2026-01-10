package com.example.ecommerce.activities.home

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.example.ecommerce.R
import com.example.ecommerce.adapter.homeadapter.ViewAllRelatedProductAdapter
import com.example.ecommerce.databinding.ActivityViewAllRelatedProductBinding
import com.example.ecommerce.model.Product

class ViewAllRelatedProduct : AppCompatActivity() {

    private lateinit var binding: ActivityViewAllRelatedProductBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityViewAllRelatedProductBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val category = intent.getStringExtra("CATEGORY_NAME") ?: "Unknown"

        // Prepare List According to Category
        val productList = when (category) {

            "SmartWatch" -> arrayListOf(
                Product(R.drawable.watch_one, "Smart Watch", "₹899","4.5"),
                Product(R.drawable.watch_two, "Smart Band", "₹499","4.5"),
                Product(R.drawable.watch_three, "Earbuds", "₹1299","4.5"),
                Product(R.drawable.watch_four, "Speaker", "₹699","4.5"),
                Product(R.drawable.watch_five, "Earbuds", "₹1299","4.5"),
                Product(R.drawable.smartwatch, "Speaker", "₹699","4.5")
            )

            "Sari" -> arrayListOf(
                Product(R.drawable.sari, "Sari", "₹899","4.5"),
                Product(R.drawable.sariredcolorlong, "Sari", "₹499","4.5"),
                Product(R.drawable.pinksari, "Sari", "₹1299","4.5"),
                Product(R.drawable.yellowsari, "Sari", "₹699","4.5"),
                Product(R.drawable.redcolorbeutifulsari, "Sari", "₹1299","4.5"),
                Product(R.drawable.embroideredsilksaree, "Sari", "₹699","4.5")
            )

            "MakeUp" -> arrayListOf(
                Product(R.drawable.lipstic_one, "Lipstick", "₹899","4.5"),
                Product(R.drawable.lipstic_two, "Lipstick", "₹499","4.5"),
                Product(R.drawable.lipstic_three, "Lipstick", "₹1299","4.5"),
                Product(R.drawable.lipstic_four, "Lipstick", "₹699","4.5"),
                Product(R.drawable.lipstic_five, "Lipstick", "₹1299","4.5"),
                Product(R.drawable.lipstic_six, "Lipstick", "₹699","4.5")
            )

            "Shoes" -> arrayListOf(
                Product(R.drawable.shoes_one, "Shoes", "₹899","4.5"),
                Product(R.drawable.shoes_two, "Shoes", "₹499","4.5"),
                Product(R.drawable.shose_three, "Shoes", "₹1299","4.5"),
                Product(R.drawable.shoes_four, "Shoes", "₹699","4.5"),
                Product(R.drawable.shoes_five, "Shoes", "₹1299","4.5"),
                Product(R.drawable.shose, "Shoes", "₹699","4.5")
            )

            else -> arrayListOf()
        }

        // Set Adapter
        val adapter = ViewAllRelatedProductAdapter(productList)
        binding.rvRelated.layoutManager = GridLayoutManager(this, 2)
        binding.rvRelated.adapter = adapter

    }

}
