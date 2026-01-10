package com.example.ecommerce.fragment.tabfragment

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.example.ecommerce.R
import com.example.ecommerce.activities.home.ProductDetailsActivity
import com.example.ecommerce.activities.home.SearchActivity
import com.example.ecommerce.activities.home.ViewAllRelatedProduct
import com.example.ecommerce.adapter.homeadapter.BannerAdapter
import com.example.ecommerce.adapter.homeadapter.DetailAdapter
import com.example.ecommerce.databinding.FragmentHomeBinding
import com.example.ecommerce.model.Product
import android.os.Looper
import androidx.viewpager2.widget.ViewPager2
import android.os.Handler

class HomeFragment : Fragment() {

    private lateinit var binding: FragmentHomeBinding
    private lateinit var trendingList: ArrayList<Product>
    private lateinit var trendingAdapter: DetailAdapter
    private var currentPage = 0
    private val autoScrollDelay = 3000L // 3 seconds
    private lateinit var handler: Handler
    private lateinit var runnable: Runnable

    val banners = listOf(
        R.drawable.banner,
        R.drawable.sari,
        R.drawable.shirt_7,
        R.drawable.shirt_6,
        R.drawable.shirt_5,
    )

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initTrendingList()
        setupTrendingRecycler()
        setupCategoryClicks()

        val adapter = BannerAdapter(banners) { position ->
            Toast.makeText(requireContext(), "Clicked banner $position", Toast.LENGTH_SHORT).show()
        }

        binding.bannerViewPager.adapter = adapter

        binding.bannerViewPager.registerOnPageChangeCallback(
            object : ViewPager2.OnPageChangeCallback() {
                override fun onPageSelected(position: Int) {
                    currentPage = position
                }
            }
        )

    }

    override fun onPause() {
        super.onPause()
        handler.removeCallbacks(runnable)
    }

    override fun onResume() {
        super.onResume()
        startAutoScroll(banners.size)
    }

    private fun startAutoScroll(size: Int) {
        handler = Handler(Looper.getMainLooper())

        runnable = Runnable {
            if (currentPage == size) {
                currentPage = 0
            }
            binding.bannerViewPager.setCurrentItem(currentPage++, true)
            handler.postDelayed(runnable, autoScrollDelay)
        }

        handler.postDelayed(runnable, autoScrollDelay)
    }

    private fun initTrendingList() {
        trendingList = arrayListOf(

            Product(R.drawable.sari, "Sari", "₹899", "4.5"),
            Product(R.drawable.sariredcolorlong, "Sari", "₹499", "4.5"),
            Product(R.drawable.pinksari, "Sari", "₹1299", "4.5"),
            Product(R.drawable.yellowsari, "Sari", "₹699", "4.5"),
            Product(R.drawable.redcolorbeutifulsari, "Sari", "₹1299", "4.5"),
            Product(R.drawable.embroideredsilksaree, "Sari", "₹699", "4.5"),

            )
    }

    private fun setupTrendingRecycler() {
        trendingAdapter = DetailAdapter(trendingList) { product ->
            openProductDetails(product)
        }

        binding.rvTrending.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.rvTrending.adapter = trendingAdapter
        binding.rvTrending.setHasFixedSize(false)

    }

    private fun setupCategoryClicks() {
        binding.catSmartWatch.setOnClickListener {
            openRelatedProduct("SmartWatch")
        }

        binding.catMakeup.setOnClickListener {
            openRelatedProduct("MakeUp")
        }

        binding.catSari.setOnClickListener {
            openRelatedProduct("Sari")
        }

        binding.catShoes.setOnClickListener {
            openRelatedProduct("Shoes")
        }

        binding.etSearch.setOnClickListener {
            val intent = Intent(requireContext(), SearchActivity::class.java)
            startActivity(intent)
        }

    }

    private fun openProductDetails(product: Product) {
        val intent = Intent(requireContext(), ProductDetailsActivity::class.java)
        intent.putExtra("IMAGE", product.image)
        intent.putExtra("TITLE", product.title)
        intent.putExtra("PRICE", product.price)
        intent.putExtra("RATE", product.rate)
        startActivity(intent)
    }

    private fun openRelatedProduct(category: String) {
        val intent = Intent(requireContext(), ViewAllRelatedProduct::class.java)
        intent.putExtra("CATEGORY_NAME", category)
        startActivity(intent)
    }

}
