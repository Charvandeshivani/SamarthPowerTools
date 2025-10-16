package com.samarth.powertools

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.chip.Chip
import com.samarth.powertools.adapters.ProductAdapter
import com.samarth.powertools.databinding.ActivityMainBinding
import com.samarth.powertools.models.Product
import com.samarth.powertools.repository.ProductRepository
import com.samarth.powertools.utils.PreferencesManager

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var prefsManager: PreferencesManager
    private lateinit var productAdapter: ProductAdapter
    private var currentProducts: List<Product> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        prefsManager = PreferencesManager(this)

        // Redirect to Login if not logged in
        if (!prefsManager.isLoggedIn) {
            navigateToLogin()
            return
        }

        setupUI()
        setupRecyclerView()
        setupListeners()
        loadProducts()
    }

    private fun setupUI() {
        // Navigation header
        val headerView = binding.navigationView.getHeaderView(0)
        prefsManager.currentUser?.let { user ->
            headerView.findViewById<TextView>(R.id.tvUserName).text = user.name
            headerView.findViewById<TextView>(R.id.tvPartyCode).text = "Party Code: ${user.partyCode}"
            headerView.findViewById<TextView>(R.id.tvPhone).text = user.phone
        }

        // Setup category chips
        setupCategories()
    }

    private fun setupCategories() {
        val categories = listOf(
            "POWER TOOLS",
            "CORDLESS TOOLS",
            "AGRICULTURE",
            "CLEANING ACCESSORIES",
            "HAND TOOLS"
        )

        categories.forEach { category ->
            val chip = Chip(this).apply {
                text = category
                isCheckable = true
                setOnClickListener { loadProductsByCategory(category) }
            }
            binding.llCategories.addView(chip)
        }
    }

    private fun setupRecyclerView() {
        productAdapter = ProductAdapter(
            onAddToCart = { product ->
                prefsManager.addToCart(product)
                Toast.makeText(this, "${product.name} added to cart", Toast.LENGTH_SHORT).show()
                updateCartBadge()
            },
            onProductClick = { product ->
                Toast.makeText(this, "Product Details: ${product.name}", Toast.LENGTH_SHORT).show()
            }
        )

        binding.rvProducts.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = productAdapter
        }
    }

    private fun setupListeners() {
        // Top bar icons
        binding.ivSearch.setOnClickListener {
            Toast.makeText(this, "Search coming soon", Toast.LENGTH_SHORT).show()
        }
        binding.ivWhatsapp.setOnClickListener {
            Toast.makeText(this, "WhatsApp support coming soon", Toast.LENGTH_SHORT).show()
        }
        binding.ivNotification.setOnClickListener {
            Toast.makeText(this, "Notifications", Toast.LENGTH_SHORT).show()
        }
        binding.ivMenu.setOnClickListener {
            binding.drawerLayout.openDrawer(GravityCompat.END)
        }

        // Bottom navigation
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    loadProducts()
                    true
                }
                R.id.nav_quick_order -> {
                    Toast.makeText(this, "Quick Order", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.nav_offers -> {
                    loadOfferProducts()
                    true
                }
                R.id.nav_category -> {
                    startActivity(Intent(this, CategoryActivity::class.java))
                    true
                }
                R.id.nav_cart -> {
                    startActivity(Intent(this, CartActivity::class.java))
                    true
                }
                else -> false
            }
        }

        // Navigation drawer
        binding.navigationView.setNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_basic_info -> Toast.makeText(this, "Basic Info", Toast.LENGTH_SHORT).show()
                R.id.nav_my_order -> Toast.makeText(this, "My Orders", Toast.LENGTH_SHORT).show()
                R.id.nav_statement -> Toast.makeText(this, "Statement", Toast.LENGTH_SHORT).show()
                R.id.nav_favorite -> {
                    val favorites = prefsManager.getFavorites()
                    if (favorites.isEmpty()) {
                        Toast.makeText(this, "No favorite items", Toast.LENGTH_SHORT).show()
                    } else {
                        productAdapter.submitList(favorites)
                    }
                }
                R.id.nav_language -> Toast.makeText(this, "Change Language", Toast.LENGTH_SHORT).show()
                R.id.nav_notifications -> Toast.makeText(this, "Notifications Settings", Toast.LENGTH_SHORT).show()
                R.id.nav_support -> Toast.makeText(this, "Support Ticket", Toast.LENGTH_SHORT).show()
                R.id.nav_warranty -> Toast.makeText(this, "Warranty Info", Toast.LENGTH_SHORT).show()
                R.id.nav_about -> Toast.makeText(this, "About Us", Toast.LENGTH_SHORT).show()
                R.id.nav_logout -> performLogout()
            }
            binding.drawerLayout.closeDrawer(GravityCompat.END)
            true
        }
    }

    private fun loadProducts() {
        currentProducts = ProductRepository.getSampleProducts()
        productAdapter.submitList(currentProducts)
    }

    private fun loadProductsByCategory(category: String) {
        currentProducts = ProductRepository.getProductsByCategory(category)
        productAdapter.submitList(currentProducts)
    }

    private fun loadOfferProducts() {
        currentProducts = ProductRepository.getSampleProducts().filter { it.hasOffer }
        productAdapter.submitList(currentProducts)
        Toast.makeText(this, "Showing ${currentProducts.size} offers", Toast.LENGTH_SHORT).show()
    }

    private fun updateCartBadge() {
        val cartSize = prefsManager.getCartItems().size
        // Optional: update badge
    }

    private fun performLogout() {
        prefsManager.logout()
        navigateToLogin()
    }

    private fun navigateToLogin() {
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }

    override fun onBackPressed() {
        if (binding.drawerLayout.isDrawerOpen(GravityCompat.END)) {
            binding.drawerLayout.closeDrawer(GravityCompat.END)
        } else super.onBackPressed()
    }
}
