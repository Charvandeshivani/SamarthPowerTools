package com.samarth.powertools.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.samarth.powertools.databinding.ItemProductBinding
import com.samarth.powertools.models.Product

class ProductAdapter(
    private val onAddToCart: (Product) -> Unit,
    private val onProductClick: (Product) -> Unit
) : ListAdapter<Product, ProductAdapter.ProductViewHolder>(ProductDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ProductViewHolder(
        private val binding: ItemProductBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(product: Product) {
            binding.apply {
                tvProductName.text = product.name
                tvCategory.text = "${product.category} -> ${product.subcategory}"
                tvOriginalPrice.text = "₹ ${product.originalPrice.toInt()}"
                tvDiscountedPrice.text = "₹ ${product.discountedPrice.toInt()}"

                // Show/hide fast delivery badge
                ivFastDelivery.visibility = if (product.isFastDelivery) View.VISIBLE else View.GONE

                // Show/hide apply offer button
                btnApplyOffer.visibility = if (product.hasOffer) View.VISIBLE else View.GONE

                // Click listeners
                root.setOnClickListener {
                    onProductClick(product)
                }

                btnAdd.setOnClickListener {
                    onAddToCart(product)
                }

                btnApplyOffer.setOnClickListener {
                    // Handle offer application
                }
            }
        }
    }

    private class ProductDiffCallback : DiffUtil.ItemCallback<Product>() {
        override fun areItemsTheSame(oldItem: Product, newItem: Product): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Product, newItem: Product): Boolean {
            return oldItem == newItem
        }
    }
}