package com.example.ecommerce.adapter.homeadapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.ecommerce.databinding.ViewallrelatedproductAdapterItemBinding
import com.example.ecommerce.model.Product

class ViewAllRelatedProductAdapter(private val list: ArrayList<Product>) : RecyclerView.Adapter<ViewAllRelatedProductAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ViewallrelatedproductAdapterItemBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ViewallrelatedproductAdapterItemBinding.inflate(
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