package com.example.ecommerce.activities.home

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.ecommerce.databinding.ActivityProductDetailsBinding

class ProductDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProductDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setOnClickListener()
    }


    private fun setOnClickListener() {
        binding.btnBuyNow.setOnClickListener {
            val intent = Intent(this, ReviewOrderActivity::class.java)
            startActivity(intent)
        }

    }

}

