package com.example.ecommerce.adapter.homeadapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.ecommerce.activities.home.ProductDetailsActivity
import com.example.ecommerce.databinding.ViewallrelatedproductAdapterItemBinding
import com.example.ecommerce.model.Product

class ViewAllRelatedProductAdapter(private val list: ArrayList<Product>) :
    RecyclerView.Adapter<ViewAllRelatedProductAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ViewallrelatedproductAdapterItemBinding) :
        RecyclerView.ViewHolder(binding.root)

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
        val product = list[position]

        holder.binding.apply {
            imgProduct.setImageResource(product.image)
            txtTitle.text = product.title
            txtPrice.text = product.price
        }

        // CLICK EVENT
        holder.itemView.setOnClickListener {
            openProductDetails(holder, product)
        }
    }

    private fun openProductDetails(holder: ViewHolder, product: Product) {
        val context = holder.itemView.context
        val intent = Intent(context, ProductDetailsActivity::class.java)
        intent.putExtra("IMAGE", product.image)
        intent.putExtra("TITLE", product.title)
        intent.putExtra("PRICE", product.price)
        intent.putExtra("RATE", product.rate)
        context.startActivity(intent)
    }
}
