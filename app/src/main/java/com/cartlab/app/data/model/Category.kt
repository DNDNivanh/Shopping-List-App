package com.cartlab.app.data.model

enum class Category(
    val displayName: String,
    val emoji: String,
    val colorHex: Long
) {
    FRUITS("Fruits", "\uD83C\uDF4E", 0xFFFFE5E5),
    VEGETABLES("Vegetables", "\uD83E\uDD66", 0xFFE5F5E0),
    DAIRY_EGGS("Dairy & Eggs", "\uD83E\uDD5B", 0xFFE5EEFF),
    MEAT_SEAFOOD("Meat & Seafood", "\uD83E\uDD69", 0xFFFFE8E0),
    BAKERY("Bakery", "\uD83C\uDF5E", 0xFFFFF3E0),
    PANTRY("Pantry", "\uD83E\uDED8", 0xFFFFF8E1),
    FROZEN("Frozen", "\u2744\uFE0F", 0xFFE0F7FA),
    BEVERAGES("Beverages", "\uD83E\uDDC3", 0xFFE8F5E9),
    SNACKS("Snacks", "\uD83C\uDF7F", 0xFFFCE4EC),
    HOUSEHOLD("Household", "\uD83C\uDFE0", 0xFFF3E5F5),
    OTHER("Other", "\uD83D\uDED2", 0xFFF5F5F5);

    companion object {
        fun fromDisplayName(name: String): Category {
            return entries.find { it.displayName.equals(name, ignoreCase = true) } ?: OTHER
        }
    }
}
