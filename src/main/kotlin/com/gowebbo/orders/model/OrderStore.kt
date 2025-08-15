package com.gowebbo.orders.model

import org.springframework.stereotype.Component
import java.util.concurrent.ConcurrentHashMap

@Component
class OrderStore {

    private val orders: MutableMap<String, Order> = ConcurrentHashMap()

    fun addOrder(order: Order) {
        orders[order.orderId] = order
    }

    fun getOrderById(orderId: String): Order? =
        orders[orderId]

    fun getAllOrders(): List<Order> =
        orders.values.toList()

    fun clear() {
        orders.clear()
    }
}
