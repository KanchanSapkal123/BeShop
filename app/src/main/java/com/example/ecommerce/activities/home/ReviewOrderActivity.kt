package com.example.ecommerce.activities.home

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.ecommerce.databinding.ActivityReviewOrderBinding

class ReviewOrderActivity : AppCompatActivity() {

    private lateinit var binding: ActivityReviewOrderBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityReviewOrderBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnProceedToPayment.setOnClickListener {


        }
    }
}




