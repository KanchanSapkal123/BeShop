package com.example.ecommerce.adapter.homeadapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.ecommerce.R
import com.google.android.material.imageview.ShapeableImageView

class BannerAdapter(private val bannerList: List<Int>, private val onBannerClick: ((Int) -> Unit)? = null) : RecyclerView.Adapter<BannerAdapter.BannerViewHolder>() {

    inner class BannerViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val bannerImage: ShapeableImageView = itemView.findViewById(R.id.imageView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BannerViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_banner, parent, false)
        return BannerViewHolder(view)
    }

    override fun onBindViewHolder(holder: BannerViewHolder, position: Int) {
        holder.bannerImage.setImageResource(bannerList[position])
        holder.bannerImage.setOnClickListener {
            onBannerClick?.invoke(position)
        }
    }

    override fun getItemCount(): Int = bannerList.size
}
