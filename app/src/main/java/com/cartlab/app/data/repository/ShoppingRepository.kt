package com.cartlab.app.data.repository

import com.cartlab.app.data.database.ShoppingItemDao
import com.cartlab.app.data.database.ShoppingListDao
import com.cartlab.app.data.model.ShoppingItem
import com.cartlab.app.data.model.ShoppingList
import kotlinx.coroutines.flow.Flow

class ShoppingRepository(
    private val listDao: ShoppingListDao,
    private val itemDao: ShoppingItemDao
) {
    // Lists
    fun getAllLists(): Flow<List<ShoppingList>> = listDao.getAllLists()

    fun getListById(listId: Long): Flow<ShoppingList?> = listDao.getListById(listId)

    suspend fun insertList(list: ShoppingList): Long = listDao.insertList(list)

    suspend fun updateList(list: ShoppingList) = listDao.updateList(list)

    suspend fun deleteList(list: ShoppingList) = listDao.deleteList(list)

    suspend fun deleteListById(listId: Long) = listDao.deleteListById(listId)

    // Items
    fun getItemsByListId(listId: Long): Flow<List<ShoppingItem>> = itemDao.getItemsByListId(listId)

    suspend fun insertItem(item: ShoppingItem): Long = itemDao.insertItem(item)

    suspend fun insertItems(items: List<ShoppingItem>) = itemDao.insertItems(items)

    suspend fun updateItem(item: ShoppingItem) = itemDao.updateItem(item)

    suspend fun deleteItem(item: ShoppingItem) = itemDao.deleteItem(item)

    suspend fun deleteItemById(itemId: Long) = itemDao.deleteItemById(itemId)

    fun getItemCount(listId: Long): Flow<Int> = itemDao.getItemCount(listId)

    fun getCompletedCount(listId: Long): Flow<Int> = itemDao.getCompletedCount(listId)

    fun getTotalItemCount(): Flow<Int> = itemDao.getTotalItemCount()

    fun getTotalCompletedCount(): Flow<Int> = itemDao.getTotalCompletedCount()
}
