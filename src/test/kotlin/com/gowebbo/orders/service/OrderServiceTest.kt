package com.gowebbo.orders.service

import com.gowebbo.orders.model.Order
import com.gowebbo.orders.model.OrderRequest
import com.gowebbo.orders.model.OrderStore
import com.gowebbo.orders.model.Status
import com.gowebbo.orders.producer.OrderKafkaProducer
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlin.test.Test
import kotlin.test.assertEquals

class OrderServiceTest {

    private val kafkaProducer = mockk<OrderKafkaProducer>(relaxed = true)
    private val orderStore = mockk<OrderStore>(relaxed = true)
    private val orderService = OrderService(kafkaProducer, orderStore)

    @Test
    fun `placeOrder should send order to Kafka and return success message`() {
        // Given
        val request = OrderRequest(customerId = "cust1", product = "product1", quantity = 2)

        // When
        val result = orderService.placeOrder(request)

        // Then
        verify(exactly = 1) { kafkaProducer.sendOrder(request) }
        assertEquals(
            "Order placed successfully for customer cust1 with product product1",
            result
        )
    }

    @Test
    fun `getAllOrders should return orders from store`() {
        // Given
        val orders = listOf(
            Order(orderId = "1", customerId = "cust1", product = "Laptop", quantity = 2, status = Status.RECEIVED),
            Order(orderId = "2", customerId = "cust2", product = "Phone", quantity = 1, status = Status.PROCESSING)
        )
        every { orderStore.getAllOrders() } returns orders

        // When
        val result = orderService.getAllOrders()

        // Then
        verify(exactly = 1) { orderStore.getAllOrders() }
        assertEquals(orders, result)
    }
}
