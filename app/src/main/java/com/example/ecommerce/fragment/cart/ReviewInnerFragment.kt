package com.example.ecommerce.fragment.cart

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.ecommerce.R
import androidx.recyclerview.widget.RecyclerView
import com.example.ecommerce.adapter.ReviewAdapter
import com.example.ecommerce.model.ViewType

class ReviewInnerFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_review_inner, container, false)

        val recyclerView = view.findViewById<RecyclerView>(R.id.reviewRecycler)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        val list = listOf(
            ViewType.ADDRESS,
            ViewType.PRODUCT,
            ViewType.DELIVERY,
            ViewType.PRICE
        )

        recyclerView.adapter = ReviewAdapter(list)

        return view
    }
}
