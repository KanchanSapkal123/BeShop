package com.example.ecommerce.adapter.homeadapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.ecommerce.databinding.ItemTrendingBinding
import com.example.ecommerce.model.Product

class TrendingAdapter(private val list: ArrayList<Product>) : RecyclerView.Adapter<TrendingAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemTrendingBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemTrendingBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]

        holder.binding.apply {
            imgProduct.setImageResource(item.image)
            txtTitle.text = item.title
            txtPrice.text = item.price
        }
    }
}