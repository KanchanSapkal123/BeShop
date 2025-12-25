package com.example.ecommerce.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.ecommerce.R
import com.example.ecommerce.model.ViewType

class ReviewAdapter(private val items: List<Int>) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    override fun getItemViewType(position: Int): Int = items[position]

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when (viewType) {

            ViewType.ADDRESS -> AddressVH(
                LayoutInflater.from(parent.context)
                    .inflate(R.layout.item_review_address, parent, false)
            )

            ViewType.PRODUCT -> ProductVH(
                LayoutInflater.from(parent.context)
                    .inflate(R.layout.item_review_product, parent, false)
            )

            ViewType.DELIVERY -> DeliveryVH(
                LayoutInflater.from(parent.context)
                    .inflate(R.layout.item_review_delivery, parent, false)
            )

            else -> PriceVH(
                LayoutInflater.from(parent.context)
                    .inflate(R.layout.item_review_price, parent, false)
            )
        }
    }

    override fun getItemCount() = items.size

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {}
}

class AddressVH(itemView: View) : RecyclerView.ViewHolder(itemView)
class ProductVH(itemView: View) : RecyclerView.ViewHolder(itemView)
class DeliveryVH(itemView: View) : RecyclerView.ViewHolder(itemView)
class PriceVH(itemView: View) : RecyclerView.ViewHolder(itemView)
