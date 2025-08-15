package com.gowebbo.orders.service

import com.gowebbo.orders.model.Order
import com.gowebbo.orders.model.OrderRequest
import com.gowebbo.orders.model.OrderStore
import com.gowebbo.orders.model.Orders
import com.gowebbo.orders.model.Status
import com.gowebbo.orders.producer.OrderKafkaProducer
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class OrderService(
    private val kafkaProducer: OrderKafkaProducer,
    private val orderStore: OrderStore
) {
    private val logger = LoggerFactory.getLogger(OrderService::class.java)

    fun placeOrder(orderRequest: OrderRequest): String {
        logger.info("Processing order: {}", orderRequest)
        kafkaProducer.sendOrder(orderRequest)
        return "Order placed successfully for customer ${orderRequest.customerId} with product ${orderRequest.product}"
    }

    fun getAllOrders(): Orders {
        logger.info("Fetching all orders")
        val orders = orderStore.getAllOrders()
        logger.info("Fetched {} orders", orders.size)
        return orders
    }
}
