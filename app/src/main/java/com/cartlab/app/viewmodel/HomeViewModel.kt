package com.cartlab.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.cartlab.app.data.database.AppDatabase
import com.cartlab.app.data.model.ShoppingItem
import com.cartlab.app.data.model.ShoppingList
import com.cartlab.app.data.repository.ShoppingRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class ListWithStats(
    val list: ShoppingList,
    val itemCount: Int,
    val completedCount: Int
)

data class HomeUiState(
    val lists: List<ListWithStats> = emptyList(),
    val totalItems: Int = 0,
    val totalCompleted: Int = 0,
    val isLoading: Boolean = true
)

class HomeViewModel(application: Application) : AndroidViewModel(application) {
    private val database = AppDatabase.getDatabase(application)
    private val repository = ShoppingRepository(
        database.shoppingListDao(),
        database.shoppingItemDao()
    )

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            combine(
                repository.getAllLists(),
                repository.getTotalItemCount(),
                repository.getTotalCompletedCount()
            ) { lists, totalItems, totalCompleted ->
                Triple(lists, totalItems, totalCompleted)
            }.collect { (lists, totalItems, totalCompleted) ->
                val listsWithStats = lists.map { list ->
                    val itemCount = MutableStateFlow(0)
                    val completedCount = MutableStateFlow(0)

                    launch {
                        repository.getItemCount(list.id).collect { itemCount.value = it }
                    }
                    launch {
                        repository.getCompletedCount(list.id).collect { completedCount.value = it }
                    }

                    // Brief delay to allow counts to populate
                    kotlinx.coroutines.delay(50)

                    ListWithStats(
                        list = list,
                        itemCount = itemCount.value,
                        completedCount = completedCount.value
                    )
                }

                _uiState.value = HomeUiState(
                    lists = listsWithStats,
                    totalItems = totalItems,
                    totalCompleted = totalCompleted,
                    isLoading = false
                )
            }
        }
    }

    fun createList(name: String, icon: String, colorHex: Long) {
        viewModelScope.launch {
            repository.insertList(
                ShoppingList(
                    name = name,
                    icon = icon,
                    colorHex = colorHex
                )
            )
        }
    }

    fun deleteList(listId: Long) {
        viewModelScope.launch {
            repository.deleteListById(listId)
        }
    }

    fun seedSampleData() {
        viewModelScope.launch {
            val lists = repository.getAllLists()
            lists.collect { existingLists ->
                if (existingLists.isEmpty()) {
                    // Create sample lists
                    val weeklyId = repository.insertList(
                        ShoppingList(name = "Weekly Groceries", icon = "\uD83D\uDED2", colorHex = 0xFF007AFF)
                    )
                    val snacksId = repository.insertList(
                        ShoppingList(name = "Healthy Snacks", icon = "\uD83E\uDD57", colorHex = 0xFF34C759)
                    )
                    val pastaId = repository.insertList(
                        ShoppingList(name = "Pasta Night", icon = "\uD83C\uDF5D", colorHex = 0xFFFF9500)
                    )

                    // Weekly Groceries items
                    repository.insertItems(listOf(
                        ShoppingItem(listId = weeklyId, name = "Bananas", category = "Fruits", quantity = 6),
                        ShoppingItem(listId = weeklyId, name = "Whole Milk", category = "Dairy & Eggs", quantity = 1),
                        ShoppingItem(listId = weeklyId, name = "Eggs", category = "Dairy & Eggs", quantity = 12),
                        ShoppingItem(listId = weeklyId, name = "Chicken Breast", category = "Meat & Seafood", quantity = 2),
                        ShoppingItem(listId = weeklyId, name = "Bread", category = "Bakery", quantity = 1, isCompleted = true),
                        ShoppingItem(listId = weeklyId, name = "Broccoli", category = "Vegetables", quantity = 1, isCompleted = true)
                    ))

                    // Healthy Snacks items
                    repository.insertItems(listOf(
                        ShoppingItem(listId = snacksId, name = "Almonds", category = "Snacks", quantity = 1),
                        ShoppingItem(listId = snacksId, name = "Greek Yogurt", category = "Dairy & Eggs", quantity = 2),
                        ShoppingItem(listId = snacksId, name = "Blueberries", category = "Fruits", quantity = 1),
                        ShoppingItem(listId = snacksId, name = "Granola Bars", category = "Snacks", quantity = 1)
                    ))

                    // Pasta Night items
                    repository.insertItems(listOf(
                        ShoppingItem(listId = pastaId, name = "Spaghetti", category = "Pantry", quantity = 1),
                        ShoppingItem(listId = pastaId, name = "Marinara Sauce", category = "Pantry", quantity = 1),
                        ShoppingItem(listId = pastaId, name = "Parmesan", category = "Dairy & Eggs", quantity = 1),
                        ShoppingItem(listId = pastaId, name = "Garlic", category = "Vegetables", quantity = 1, isCompleted = true),
                        ShoppingItem(listId = pastaId, name = "Italian Sausage", category = "Meat & Seafood", quantity = 1, isCompleted = true)
                    ))
                }
                return@collect
            }
        }
    }
}
