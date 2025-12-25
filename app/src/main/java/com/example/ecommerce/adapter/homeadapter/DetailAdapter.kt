package com.example.ecommerce.adapter.homeadapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.ecommerce.databinding.ItemTrendingBinding
import com.example.ecommerce.model.Product

class DetailAdapter(
    private val list: ArrayList<Product>,
    private val onItemClick: (Product) -> Unit
) : RecyclerView.Adapter<DetailAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemTrendingBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Product) {
            binding.imgProduct.setImageResource(item.image)
            binding.txtTitle.text = item.title
            binding.txtPrice.text = item.price

            binding.root.setOnClickListener {
                onItemClick(item)
            }
        }
    }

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
        holder.bind(list[position])
    }
}