package com.samarth.powertools.utils

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.samarth.powertools.models.CartItem
import com.samarth.powertools.models.Product
import com.samarth.powertools.models.User

class PreferencesManager(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val gson = Gson()

    companion object {
        private const val PREFS_NAME = "SamarthPowerToolsPrefs"
        private const val KEY_IS_LOGGED_IN = "is_logged_in"
        private const val KEY_USER = "user"
        private const val KEY_CART = "cart"
        private const val KEY_FAVORITES = "favorites"
    }

    var isLoggedIn: Boolean
        get() = prefs.getBoolean(KEY_IS_LOGGED_IN, false)
        set(value) = prefs.edit().putBoolean(KEY_IS_LOGGED_IN, value).apply()

    var currentUser: User?
        get() {
            val json = prefs.getString(KEY_USER, null)
            return if (json != null) {
                gson.fromJson(json, User::class.java)
            } else null
        }
        set(value) {
            if (value != null) {
                val json = gson.toJson(value)
                prefs.edit().putString(KEY_USER, json).apply()
            } else {
                prefs.edit().remove(KEY_USER).apply()
            }
        }

    fun getCartItems(): MutableList<CartItem> {
        val json = prefs.getString(KEY_CART, null)
        return if (json != null) {
            val type = object : TypeToken<MutableList<CartItem>>() {}.type
            gson.fromJson(json, type)
        } else {
            mutableListOf()
        }
    }

    fun saveCartItems(items: List<CartItem>) {
        val json = gson.toJson(items)
        prefs.edit().putString(KEY_CART, json).apply()
    }

    fun addToCart(product: Product) {
        val cart = getCartItems()
        val existingItem = cart.find { it.product.id == product.id }

        if (existingItem != null) {
            existingItem.quantity++
        } else {
            cart.add(CartItem(product, 1))
        }

        saveCartItems(cart)
    }

    fun removeFromCart(productId: String) {
        val cart = getCartItems()
        cart.removeAll { it.product.id == productId }
        saveCartItems(cart)
    }

    fun clearCart() {
        prefs.edit().remove(KEY_CART).apply()
    }

    fun getFavorites(): MutableList<Product> {
        val json = prefs.getString(KEY_FAVORITES, null)
        return if (json != null) {
            val type = object : TypeToken<MutableList<Product>>() {}.type
            gson.fromJson(json, type)
        } else {
            mutableListOf()
        }
    }

    fun saveFavorites(favorites: List<Product>) {
        val json = gson.toJson(favorites)
        prefs.edit().putString(KEY_FAVORITES, json).apply()
    }

    fun addToFavorites(product: Product) {
        val favorites = getFavorites()
        if (!favorites.any { it.id == product.id }) {
            favorites.add(product)
            saveFavorites(favorites)
        }
    }

    fun removeFromFavorites(productId: String) {
        val favorites = getFavorites()
        favorites.removeAll { it.id == productId }
        saveFavorites(favorites)
    }

    fun isFavorite(productId: String): Boolean {
        return getFavorites().any { it.id == productId }
    }

    fun logout() {
        prefs.edit().clear().apply()
    }
}