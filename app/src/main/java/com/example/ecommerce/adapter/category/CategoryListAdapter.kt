package com.example.ecommerce.adapter.category

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.ecommerce.model.CategoryModel
import com.example.ecommerce.databinding.ItemAllCategoryBinding

data class CategorySection(
    val title: String,
    val items: List<CategoryModel>
)

class CategoryListAdapter(private val items: List<CategoryModel>, private val onClick: (Int) -> Unit) : RecyclerView.Adapter<CategoryListAdapter.VH>() {

    private var selectedPos = 0

    fun select(position: Int) {
        val oldPos = selectedPos
        selectedPos = position
        notifyItemChanged(oldPos)
        notifyItemChanged(selectedPos)
    }

    inner class VH(val binding: ItemAllCategoryBinding) :
        RecyclerView.ViewHolder(binding.root) {

        init {
            binding.root.setOnClickListener {
                val pos = adapterPosition
                if (pos != RecyclerView.NO_POSITION) {
                    onClick(pos)
                    select(pos)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemAllCategoryBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val binding = holder.binding
        val item = items[position]

        // Set name & icon
        binding.txtCategory.text = item.name
        binding.imgCategory.setImageResource(item.image)

        // Selected UI
        if (position == selectedPos) {
            binding.root.setBackgroundColor(Color.parseColor("#F43397"))
            binding.txtCategory.setTextColor(Color.WHITE)
        } else {
            binding.root.setBackgroundColor(Color.TRANSPARENT)
            binding.txtCategory.setTextColor(Color.BLACK)
        }
    }

    override fun getItemCount(): Int = items.size
}

private fun Any.setImageResource(icon: Any) {}
