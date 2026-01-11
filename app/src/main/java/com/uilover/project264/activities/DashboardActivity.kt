package com.uilover.project264.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.CompositePageTransformer
import androidx.viewpager2.widget.MarginPageTransformer
import com.uilover.project264.adapters.BrandsAdapter
import com.uilover.project264.adapters.PopularAdapter
import com.uilover.project264.adapters.SliderAdapter
import com.uilover.project264.databinding.ActivityMainBinding
import com.uilover.project264.model.SliderModel
import com.uilover.project264.viewModel.MainViewModel

class DashboardActivity : AppCompatActivity() {
    private val viewModel: MainViewModel by lazy {
        ViewModelProvider(this).get(MainViewModel::class.java)
    }

    private lateinit var binding: ActivityMainBinding

    private val brandsAdapter = BrandsAdapter(mutableListOf())
    private val popularAdapter = PopularAdapter(mutableListOf())


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        initUI()
    }

    private fun initUI() {
        initBrands()
        initBanners()
        initPopulars()
        initBotomNavigation()
    }

    private fun initBotomNavigation() {
        binding.cartBtn.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }
        binding.imageView33.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }

    private fun initPopulars() {
        binding.apply {
            recyclerviewPopular.layoutManager = LinearLayoutManager(this@DashboardActivity)
            recyclerviewPopular.adapter = popularAdapter
            progressBarPopular.visibility = View.VISIBLE

            viewModel.popular.observe(this@DashboardActivity) { data ->
                popularAdapter.updateDate(data)
                progressBarPopular.visibility = View.GONE
            }
            viewModel.loadPopular()
        }
    }

    private fun initBrands() {
        binding.apply {
            recyclerViewBrands.layoutManager =
                LinearLayoutManager(
                    this@DashboardActivity,
                    LinearLayoutManager.HORIZONTAL, false
                )
            recyclerViewBrands.adapter = brandsAdapter
            progressBarBrands.visibility = View.VISIBLE

            viewModel.brands.observe(this@DashboardActivity) { data ->
                brandsAdapter.updateData(data)
                progressBarBrands.visibility = View.GONE
            }
            viewModel.loadBrands()

        }
    }


    private fun initBanners() {
        binding.apply {
            progressBarBanner.visibility = View.VISIBLE
            viewModel.banners.observe(this@DashboardActivity) { data ->
                SetupBanners(data)
                progressBarBanner.visibility = View.GONE
            }
            viewModel.loadBanners()
        }
    }


    private fun SetupBanners(image: List<SliderModel>) {
        binding.viewpagerSlider.apply {
            adapter = SliderAdapter(image, this)
            clipToPadding = false
            clipChildren = false
            offscreenPageLimit = 3
            (getChildAt(0) as? RecyclerView)?.overScrollMode =
                RecyclerView.OVER_SCROLL_NEVER
            setPageTransformer(CompositePageTransformer().apply {
                addTransformer(MarginPageTransformer(40))
            })
        }

        binding.dotIndicator.apply {
            visibility = if (image.size > 1) View.VISIBLE else View.GONE
            if (image.size > 1) attachTo(binding.viewpagerSlider)
        }
    }
}