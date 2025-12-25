package com.example.ecommerce.adapter

//class CategoryAdapter(private val items: List<CategoryModel>, private val onClick: (Int) -> Unit) : RecyclerView.Adapter<CategoryAdapter.VH>() {
//
//    inner class VH(view: View) : RecyclerView.ViewHolder(view) {
//        val img: ImageView = view.findViewById(R.id.imgCategory)
//        val tv: TextView = view.findViewById(R.id.txtCategory)
//
//        init {
//            view.setOnClickListener {
//                val pos = bindingAdapterPosition
//                if (pos != RecyclerView.NO_POSITION) onClick(pos)
//            }
//        }
//    }
//
//    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
//        val view = LayoutInflater.from(parent.context)
//            .inflate(R.layout.item_category, parent, false)
//        return VH(view)
//    }
//
//    override fun onBindViewHolder(holder: VH, position: Int) {
//        val item = items[position]
//        holder.tv.text = item.name
//        holder.img.setImageResource(item.image)
//    }
//
//    override fun getItemCount() = items.size
//}


