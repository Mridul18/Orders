package com.gowebbo.orders.model

data class OrderRequest(
    val customerId: String,
    val product: String,
    val quantity: Int
) {
    fun toOrder(orderId: String, status: Status): Order {
        return Order(
            orderId = orderId,
            customerId = customerId,
            product = product,
            quantity = quantity,
            status = status
        )
    }
}

data class Order(
    val orderId: String,
    val customerId: String,
    val product: String,
    val quantity: Int,
    val status: Status
)

typealias Orders = List<Order>
