package com.example.ecommerce.fragment.cart

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.ecommerce.R
import com.example.ecommerce.adapter.CartAdapter
import com.example.ecommerce.databinding.FragmentCartInnerBinding
import com.example.ecommerce.model.CartItem

class CartInnerFragment : Fragment(), CartAdapter.CartUpdateListener {

    private lateinit var binding: FragmentCartInnerBinding
    private lateinit var adapter: CartAdapter
    private var cartList = ArrayList<CartItem>()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentCartInnerBinding.inflate(inflater, container, false)

        setupCartList()

        return binding.root
    }

    private fun setupCartList() {
        cartList.add(CartItem(R.drawable.frok_3, "Stylish Women Dress", 399, 799))
        cartList.add(CartItem(R.drawable.frok_3, "Latest Women Kurti", 299, 699))
        cartList.add(CartItem(R.drawable.frok_3, "Trendy Top for Women", 199, 499))

        adapter = CartAdapter(cartList, this)

        binding.recyclerCart.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerCart.adapter = adapter
    }

    override fun onCartUpdated() {
        // Update price detail card if needed
    }

    override fun onItemRemoved(position: Int) {
        cartList.removeAt(position)
        adapter.notifyItemRemoved(position)
    }
}
