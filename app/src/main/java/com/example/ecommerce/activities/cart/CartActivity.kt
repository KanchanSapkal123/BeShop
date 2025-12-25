package com.example.ecommerce.activities.cart

import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.ecommerce.R
import com.example.ecommerce.databinding.ActivityCartBinding
import com.example.ecommerce.fragment.cart.CartInnerFragment
import com.example.ecommerce.fragment.cart.PaymentInnerFragment
import com.example.ecommerce.fragment.cart.ReviewInnerFragment

class CartActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCartBinding
    private var step = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, 0, systemBars.right, 0)
            insets
        }

        // Load first step
        loadInner(CartInnerFragment())
        updateSteps(1)

        binding.btnContinue.setOnClickListener {
            when (step) {
                1 -> {
                    loadInner(ReviewInnerFragment())
                    updateSteps(2)
                    step = 2
                }

                2 -> {
                    loadInner(PaymentInnerFragment())
                    updateSteps(3)
                    step = 3
                }
            }
        }

        binding.btnPrevious.setOnClickListener {
            when (step) {

                2 -> {
                    loadInner(CartInnerFragment())
                    updateSteps(1)
                    step = 1
                }

                3 -> {
                    loadInner(ReviewInnerFragment())
                    updateSteps(2)
                    step = 2
                }
            }
        }

    }

    private fun loadInner(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.cartFlowFrame, fragment)
            .commit()
    }

    private fun updateSteps(step: Int) {

        binding.stepCartCircle.setBackgroundResource(
            if (step >= 1) R.drawable.step_circle_selected else R.drawable.step_circle_unselected
        )

        binding.stepReviewCircle.setBackgroundResource(
            if (step >= 2) R.drawable.step_circle_selected else R.drawable.step_circle_unselected
        )

        binding.stepPaymentCircle.setBackgroundResource(
            if (step >= 3) R.drawable.step_circle_selected else R.drawable.step_circle_unselected
        )

        binding.line1.setBackgroundColor(
            if (step >= 2) Color.parseColor("#F43397") else Color.parseColor("#D3D3D3")
        )

        binding.line2.setBackgroundColor(
            if (step >= 3) Color.parseColor("#F43397") else Color.parseColor("#D3D3D3")
        )
    }


}
