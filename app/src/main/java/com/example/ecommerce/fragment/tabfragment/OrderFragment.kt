package com.example.ecommerce.fragment.tabfragment

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.ecommerce.R
import com.example.ecommerce.databinding.FragmentCartBinding
import com.example.ecommerce.fragment.cart.CartInnerFragment
import com.example.ecommerce.fragment.cart.PaymentInnerFragment
import com.example.ecommerce.fragment.cart.ReviewInnerFragment

class OrderFragment : Fragment() {

    private var _binding: FragmentCartBinding? = null
    private val binding get() = _binding!!

    private var step = 1

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCartBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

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
    }

    private fun loadInner(fragment: Fragment) {
        childFragmentManager.beginTransaction()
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

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
