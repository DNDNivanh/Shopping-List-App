package com.cartlab.app.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.cartlab.app.data.model.ShoppingItem
import kotlinx.coroutines.flow.Flow

@Dao
interface ShoppingItemDao {

    @Query("SELECT * FROM shopping_items WHERE listId = :listId ORDER BY isCompleted ASC, sortOrder ASC")
    fun getItemsByListId(listId: Long): Flow<List<ShoppingItem>>

    @Query("SELECT * FROM shopping_items WHERE id = :itemId")
    suspend fun getItemById(itemId: Long): ShoppingItem?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItem(item: ShoppingItem): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItems(items: List<ShoppingItem>)

    @Update
    suspend fun updateItem(item: ShoppingItem)

    @Delete
    suspend fun deleteItem(item: ShoppingItem)

    @Query("DELETE FROM shopping_items WHERE id = :itemId")
    suspend fun deleteItemById(itemId: Long)

    @Query("SELECT COUNT(*) FROM shopping_items WHERE listId = :listId")
    fun getItemCount(listId: Long): Flow<Int>

    @Query("SELECT COUNT(*) FROM shopping_items WHERE listId = :listId AND isCompleted = 1")
    fun getCompletedCount(listId: Long): Flow<Int>

    @Query("SELECT COUNT(*) FROM shopping_items")
    fun getTotalItemCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM shopping_items WHERE isCompleted = 1")
    fun getTotalCompletedCount(): Flow<Int>
}
