package com.samarth.powertools.repository

import com.samarth.powertools.models.Category
import com.samarth.powertools.models.Product

object ProductRepository {

    fun getCategories(): List<Category> {
        return listOf(
            Category("1", "AIR BLOWER", android.R.drawable.ic_menu_gallery),
            Category("2", "ANGLE GRINDER", android.R.drawable.ic_menu_gallery),
            Category("3", "BELT SANDER", android.R.drawable.ic_menu_gallery),
            Category("4", "BENCH GRINDER", android.R.drawable.ic_menu_gallery),
            Category("5", "CIRCULAR SAW", android.R.drawable.ic_menu_gallery),
            Category("6", "CORE CUTTER", android.R.drawable.ic_menu_gallery),
            Category("7", "CUT OFF MACHINE", android.R.drawable.ic_menu_gallery),
            Category("8", "DEMOLITION HAMMER", android.R.drawable.ic_menu_gallery),
            Category("9", "DIE GRINDER", android.R.drawable.ic_menu_gallery),
            Category("10", "DRILL", android.R.drawable.ic_menu_gallery),
            Category("11", "HEAT GUN", android.R.drawable.ic_menu_gallery),
            Category("12", "DRILL IMPACT TYPE", android.R.drawable.ic_menu_gallery),
            Category("13", "IMPACT WRENCH", android.R.drawable.ic_menu_gallery),
            Category("14", "JIGSAW", android.R.drawable.ic_menu_gallery),
            Category("15", "MAGNETIC DRILL", android.R.drawable.ic_menu_gallery),
            Category("16", "MARBLE CUTTER", android.R.drawable.ic_menu_gallery),
            Category("17", "MITRE SAW", android.R.drawable.ic_menu_gallery),
            Category("18", "ROTARY HAMMER", android.R.drawable.ic_menu_gallery),
            Category("19", "SANDER", android.R.drawable.ic_menu_gallery),
            Category("20", "SCREW DRIVER", android.R.drawable.ic_menu_gallery),
            Category("21", "STRAIGHT GRINDER", android.R.drawable.ic_menu_gallery)
        )
    }

    fun getSampleProducts(): List<Product> {
        return listOf(
            Product(
                id = "1",
                name = "OPEL 5332 - ELECTRIC BLOWER 600W",
                description = "600W Electric Air Blower with variable speed control",
                category = "POWER TOOLS",
                subcategory = "AIR BLOWER",
                brand = "OPEL",
                originalPrice = 1030.0,
                discountedPrice = 783.0,
                imageUrl = "",
                isFastDelivery = true,
                hasOffer = true
            ),
            Product(
                id = "2",
                name = "OPEL EB550 - 550W ELECTRIC BLOWER",
                description = "550W Electric Blower with dust collection",
                category = "POWER TOOLS",
                subcategory = "AIR BLOWER",
                brand = "OPEL",
                originalPrice = 1172.0,
                discountedPrice = 890.0,
                imageUrl = "",
                isFastDelivery = true,
                hasOffer = true
            ),
            Product(
                id = "3",
                name = "OPEL 5331 - ELECTRIC BLOWER (700W)",
                description = "700W Electric Blower with adjustable air flow",
                category = "POWER TOOLS",
                subcategory = "AIR BLOWER",
                brand = "OPEL",
                originalPrice = 1383.0,
                discountedPrice = 1051.0,
                imageUrl = "",
                isFastDelivery = true,
                hasOffer = true
            ),
            Product(
                id = "4",
                name = "OPEL EB650 - 750WT ELECTRIC BLOWER",
                description = "750W Electric Blower with turbo mode",
                category = "POWER TOOLS",
                subcategory = "AIR BLOWER",
                brand = "OPEL",
                originalPrice = 1500.0,
                discountedPrice = 1200.0,
                imageUrl = "",
                isFastDelivery = false,
                hasOffer = true
            ),
            Product(
                id = "5",
                name = "ANGLE GRINDER 850W",
                description = "Heavy duty angle grinder for cutting and grinding",
                category = "POWER TOOLS",
                subcategory = "ANGLE GRINDER",
                brand = "OPEL",
                originalPrice = 2500.0,
                discountedPrice = 1899.0,
                imageUrl = "",
                isFastDelivery = true,
                hasOffer = true
            ),
            Product(
                id = "6",
                name = "IMPACT DRILL 13MM",
                description = "13mm impact drill with variable speed",
                category = "POWER TOOLS",
                subcategory = "DRILL",
                brand = "OPEL",
                originalPrice = 3200.0,
                discountedPrice = 2499.0,
                imageUrl = "",
                isFastDelivery = true,
                hasOffer = false
            ),
            Product(
                id = "7",
                name = "CIRCULAR SAW 1400W",
                description = "1400W circular saw with laser guide",
                category = "POWER TOOLS",
                subcategory = "CIRCULAR SAW",
                brand = "OPEL",
                originalPrice = 4500.0,
                discountedPrice = 3599.0,
                imageUrl = "",
                isFastDelivery = false,
                hasOffer = true
            ),
            Product(
                id = "8",
                name = "ROTARY HAMMER 800W",
                description = "800W rotary hammer with SDS chuck",
                category = "POWER TOOLS",
                subcategory = "ROTARY HAMMER",
                brand = "OPEL",
                originalPrice = 5200.0,
                discountedPrice = 4299.0,
                imageUrl = "",
                isFastDelivery = true,
                hasOffer = true
            )
        )
    }

    fun getProductsByCategory(category: String): List<Product> {
        return getSampleProducts().filter {
            it.subcategory.equals(category, ignoreCase = true)
        }
    }

    fun searchProducts(query: String): List<Product> {
        return getSampleProducts().filter {
            it.name.contains(query, ignoreCase = true) ||
                    it.description.contains(query, ignoreCase = true) ||
                    it.category.contains(query, ignoreCase = true)
        }
    }
}