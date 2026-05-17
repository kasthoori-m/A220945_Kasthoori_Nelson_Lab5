package com.example.a220945_kasthoori_nelson_lab5

import kotlinx.coroutines.flow.Flow

class OrderRepository(private val orderDao: OrderDao) {

    // Matched to the ViewModel's expected "allOrders"
    val allOrders: Flow<List<OrderEntity>> = orderDao.getAllOrders()

    // Matched to the ViewModel's expected "insert", "delete", "update"
    suspend fun insert(order: OrderEntity) = orderDao.insert(order)

    suspend fun delete(order: OrderEntity) = orderDao.delete(order)

    suspend fun update(order: OrderEntity) = orderDao.update(order)

    fun getOrderStream(id: Int): Flow<OrderEntity?> = orderDao.getOrder(id)
}