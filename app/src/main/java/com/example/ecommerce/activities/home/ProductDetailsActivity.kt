package com.example.ecommerce.activities.home

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.ecommerce.R
import com.example.ecommerce.databinding.ActivityProductDetailsBinding

class ProductDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProductDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Receive data from Intent
        val image = intent.getIntExtra("IMAGE", R.drawable.smartwatch) // default image
        val title = intent.getStringExtra("TITLE") ?: "Product"
        val price = intent.getStringExtra("PRICE") ?: "₹0"
        val rate = intent.getStringExtra("RATE") ?: "₹0"

        // Set data to views
        binding.ivProduct.setImageResource(image)
        binding.tvProductName.text = title
        binding.tvProductPrice.text = price
        binding.tvRating.text = rate

        // Set other static data if needed
        binding.tvProductDesc.text = "• Battery Life: 7 Days\n• Bluetooth Version: 5.1\n• Waterproof: IP67\n• Fitness Tracking Features Included"
        binding.tvRatingCount.text = "12,450 Ratings"
        binding.tvDeliveryInfo.text = "• Delivery in 4–6 days\n• COD Available\n• Easy Return Replacement"

        setOnClickListener()
    }

    private fun setOnClickListener() {
        binding.btnBuyNow.setOnClickListener {
            val intent = Intent(this, ReviewOrderActivity::class.java)
            startActivity(intent)
        }
    }
}
