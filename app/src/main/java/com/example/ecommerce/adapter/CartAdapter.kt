package com.example.ecommerce.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.ecommerce.databinding.ItemCartBinding
import com.example.ecommerce.model.CartItem

class CartAdapter(
    private val cartList: ArrayList<CartItem>,
    private val listener: CartUpdateListener
) : RecyclerView.Adapter<CartAdapter.CartVH>() {

    interface CartUpdateListener {
        fun onCartUpdated()
        fun onItemRemoved(position: Int)
    }

    inner class CartVH(val binding: ItemCartBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartVH {
        val binding = ItemCartBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CartVH(binding)
    }

    override fun onBindViewHolder(holder: CartVH, position: Int) {
        val item = cartList[position]

        holder.binding.productImage.setImageResource(item.image)
        holder.binding.productTitle.text = item.title
        holder.binding.productPrice.text = "₹${item.price}"
        holder.binding.productOldPrice.text = "₹${item.oldPrice}"
        holder.binding.txtQty.text = item.qty.toString()

        // PLUS BUTTON
        holder.binding.btnPlus.setOnClickListener {
            item.qty++
            notifyItemChanged(position)
            listener.onCartUpdated()
        }

        // MINUS BUTTON
        holder.binding.btnMinus.setOnClickListener {
            if (item.qty > 1) {
                item.qty--
                notifyItemChanged(position)
                listener.onCartUpdated()
            }
        }

        // REMOVE BUTTON
        holder.binding.btnRemove.setOnClickListener {
            listener.onItemRemoved(position)
        }
    }

    override fun getItemCount() = cartList.size
}


