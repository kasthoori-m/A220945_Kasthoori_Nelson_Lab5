package com.example.a220945_kasthoori_nelson_lab5

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface OrderDao {

    // Matches orderDao.getAllOrders()
    @Query("SELECT * FROM order_table ORDER BY id ASC")
    fun getAllOrders(): Flow<List<OrderEntity>>

    // Matches orderDao.getOrder(id) - FIXES YOUR FIRST ERROR
    @Query("SELECT * FROM order_table WHERE id = :id")
    fun getOrder(id: Int): Flow<OrderEntity?>

    // Matches orderDao.insert(order)
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(order: OrderEntity)

    // Matches orderDao.update(order) - FIXES YOUR SECOND ERROR
    @Update
    suspend fun update(order: OrderEntity)

    // Matches orderDao.delete(order) - FIXES YOUR THIRD ERROR
    @Delete
    suspend fun delete(order: OrderEntity)
}