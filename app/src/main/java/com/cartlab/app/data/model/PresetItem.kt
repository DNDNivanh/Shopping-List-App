package com.cartlab.app.data.model

data class PresetItem(
    val name: String,
    val category: Category,
    val emoji: String,
    val imageUrl: String? = null
)

object PresetItems {
    val all = listOf(
        // Fruits
        PresetItem("Apples", Category.FRUITS, "\uD83C\uDF4E"),
        PresetItem("Bananas", Category.FRUITS, "\uD83C\uDF4C"),
        PresetItem("Oranges", Category.FRUITS, "\uD83C\uDF4A"),
        PresetItem("Strawberries", Category.FRUITS, "\uD83C\uDF53"),
        PresetItem("Grapes", Category.FRUITS, "\uD83C\uDF47"),
        PresetItem("Avocados", Category.FRUITS, "\uD83E\uDD51"),
        PresetItem("Lemons", Category.FRUITS, "\uD83C\uDF4B"),
        PresetItem("Blueberries", Category.FRUITS, "\uD83E\uDED0"),
        PresetItem("Pineapple", Category.FRUITS, "\uD83C\uDF4D"),
        PresetItem("Mangoes", Category.FRUITS, "\uD83E\uDD6D"),
        PresetItem("Watermelon", Category.FRUITS, "\uD83C\uDF49"),
        PresetItem("Peaches", Category.FRUITS, "\uD83C\uDF51"),

        // Vegetables
        PresetItem("Broccoli", Category.VEGETABLES, "\uD83E\uDD66"),
        PresetItem("Carrots", Category.VEGETABLES, "\uD83E\uDD55"),
        PresetItem("Tomatoes", Category.VEGETABLES, "\uD83C\uDF45"),
        PresetItem("Onions", Category.VEGETABLES, "\uD83E\uDDC5"),
        PresetItem("Potatoes", Category.VEGETABLES, "\uD83E\uDD54"),
        PresetItem("Lettuce", Category.VEGETABLES, "\uD83E\uDD6C"),
        PresetItem("Bell Peppers", Category.VEGETABLES, "\uD83E\uDED1"),
        PresetItem("Cucumbers", Category.VEGETABLES, "\uD83E\uDD52"),
        PresetItem("Spinach", Category.VEGETABLES, "\uD83C\uDF43"),
        PresetItem("Mushrooms", Category.VEGETABLES, "\uD83C\uDF44"),
        PresetItem("Corn", Category.VEGETABLES, "\uD83C\uDF3D"),
        PresetItem("Garlic", Category.VEGETABLES, "\uD83E\uDDC4"),

        // Dairy & Eggs
        PresetItem("Whole Milk", Category.DAIRY_EGGS, "\uD83E\uDD5B"),
        PresetItem("Eggs", Category.DAIRY_EGGS, "\uD83E\uDD5A"),
        PresetItem("Butter", Category.DAIRY_EGGS, "\uD83E\uDDC8"),
        PresetItem("Cheese", Category.DAIRY_EGGS, "\uD83E\uDDC0"),
        PresetItem("Yogurt", Category.DAIRY_EGGS, "\uD83E\uDD5B"),
        PresetItem("Cream", Category.DAIRY_EGGS, "\uD83E\uDD5B"),

        // Meat & Seafood
        PresetItem("Chicken Breast", Category.MEAT_SEAFOOD, "\uD83C\uDF57"),
        PresetItem("Ground Beef", Category.MEAT_SEAFOOD, "\uD83E\uDD69"),
        PresetItem("Salmon", Category.MEAT_SEAFOOD, "\uD83E\uDD69"),
        PresetItem("Shrimp", Category.MEAT_SEAFOOD, "\uD83E\uDD90"),
        PresetItem("Pork Chops", Category.MEAT_SEAFOOD, "\uD83E\uDD69"),
        PresetItem("Bacon", Category.MEAT_SEAFOOD, "\uD83E\uDD53"),

        // Bakery
        PresetItem("Bread", Category.BAKERY, "\uD83C\uDF5E"),
        PresetItem("Bagels", Category.BAKERY, "\uD83E\uDD6F"),
        PresetItem("Croissants", Category.BAKERY, "\uD83E\uDD50"),
        PresetItem("Tortillas", Category.BAKERY, "\uD83E\uDED3"),
        PresetItem("Muffins", Category.BAKERY, "\uD83E\uDDC1"),
        PresetItem("Rolls", Category.BAKERY, "\uD83C\uDF5E"),

        // Pantry
        PresetItem("Rice", Category.PANTRY, "\uD83C\uDF5A"),
        PresetItem("Pasta", Category.PANTRY, "\uD83C\uDF5D"),
        PresetItem("Olive Oil", Category.PANTRY, "\uD83E\uDED2"),
        PresetItem("Flour", Category.PANTRY, "\uD83C\uDF3E"),
        PresetItem("Sugar", Category.PANTRY, "\uD83E\uDDC2"),
        PresetItem("Salt", Category.PANTRY, "\uD83E\uDDC2"),

        // Beverages
        PresetItem("Water", Category.BEVERAGES, "\uD83D\uDCA7"),
        PresetItem("Orange Juice", Category.BEVERAGES, "\uD83E\uDDC3"),
        PresetItem("Coffee", Category.BEVERAGES, "\u2615"),
        PresetItem("Tea", Category.BEVERAGES, "\uD83C\uDF75"),
        PresetItem("Soda", Category.BEVERAGES, "\uD83E\uDD64"),

        // Snacks
        PresetItem("Chips", Category.SNACKS, "\uD83C\uDF5F"),
        PresetItem("Crackers", Category.SNACKS, "\uD83C\uDF6A"),
        PresetItem("Nuts", Category.SNACKS, "\uD83E\uDD5C"),
        PresetItem("Granola Bars", Category.SNACKS, "\uD83C\uDF6B"),
        PresetItem("Popcorn", Category.SNACKS, "\uD83C\uDF7F"),

        // Household
        PresetItem("Paper Towels", Category.HOUSEHOLD, "\uD83E\uDDFB"),
        PresetItem("Dish Soap", Category.HOUSEHOLD, "\uD83E\uDDF4"),
        PresetItem("Trash Bags", Category.HOUSEHOLD, "\uD83D\uDDD1\uFE0F"),
        PresetItem("Sponges", Category.HOUSEHOLD, "\uD83E\uDDFD"),
        PresetItem("Laundry Detergent", Category.HOUSEHOLD, "\uD83E\uDDF4")
    )

    fun getByCategory(category: Category): List<PresetItem> {
        return all.filter { it.category == category }
    }

    fun search(query: String): List<PresetItem> {
        return all.filter { it.name.contains(query, ignoreCase = true) }
    }
}
