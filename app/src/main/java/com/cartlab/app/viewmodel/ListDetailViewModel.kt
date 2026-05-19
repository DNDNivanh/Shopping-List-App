package com.cartlab.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.cartlab.app.data.database.AppDatabase
import com.cartlab.app.data.model.ShoppingItem
import com.cartlab.app.data.model.ShoppingList
import com.cartlab.app.data.repository.ShoppingRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

data class ListDetailUiState(
    val list: ShoppingList? = null,
    val toBuyItems: List<ShoppingItem> = emptyList(),
    val completedItems: List<ShoppingItem> = emptyList(),
    val totalItems: Int = 0,
    val completedCount: Int = 0,
    val progressPercent: Int = 0,
    val isLoading: Boolean = true
)

class ListDetailViewModel(application: Application) : AndroidViewModel(application) {
    private val database = AppDatabase.getDatabase(application)
    private val repository = ShoppingRepository(
        database.shoppingListDao(),
        database.shoppingItemDao()
    )

    private val _uiState = MutableStateFlow(ListDetailUiState())
    val uiState: StateFlow<ListDetailUiState> = _uiState.asStateFlow()

    private var currentListId: Long = -1

    fun loadList(listId: Long) {
        if (currentListId == listId) return
        currentListId = listId

        viewModelScope.launch {
            combine(
                repository.getListById(listId),
                repository.getItemsByListId(listId)
            ) { list, items ->
                Pair(list, items)
            }.collect { (list, items) ->
                val toBuy = items.filter { !it.isCompleted }
                val completed = items.filter { it.isCompleted }
                val total = items.size
                val doneCount = completed.size
                val percent = if (total > 0) (doneCount * 100) / total else 0

                _uiState.value = ListDetailUiState(
                    list = list,
                    toBuyItems = toBuy,
                    completedItems = completed,
                    totalItems = total,
                    completedCount = doneCount,
                    progressPercent = percent,
                    isLoading = false
                )
            }
        }
    }

    fun toggleItemCompleted(item: ShoppingItem) {
        viewModelScope.launch {
            repository.updateItem(item.copy(isCompleted = !item.isCompleted))
        }
    }

    fun incrementQuantity(item: ShoppingItem) {
        viewModelScope.launch {
            repository.updateItem(item.copy(quantity = item.quantity + 1))
        }
    }

    fun decrementQuantity(item: ShoppingItem) {
        if (item.quantity > 1) {
            viewModelScope.launch {
                repository.updateItem(item.copy(quantity = item.quantity - 1))
            }
        }
    }

    fun addItem(name: String, category: String, quantity: Int = 1, imagePath: String? = null) {
        viewModelScope.launch {
            repository.insertItem(
                ShoppingItem(
                    listId = currentListId,
                    name = name,
                    category = category,
                    quantity = quantity,
                    imagePath = imagePath
                )
            )
        }
    }

    fun deleteItem(item: ShoppingItem) {
        viewModelScope.launch {
            repository.deleteItem(item)
        }
    }
}
