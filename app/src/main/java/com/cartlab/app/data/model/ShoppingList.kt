package com.cartlab.app.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "shopping_lists")
data class ShoppingList(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val icon: String = "\uD83D\uDED2",
    val coverImagePath: String? = null,
    val colorHex: Long = 0xFF007AFF,
    val createdAt: Long = System.currentTimeMillis()
)
