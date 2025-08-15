package com.gowebbo.orders.model

import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Nested
import kotlin.test.Test

class OrderStoreTest {

    private lateinit var orderStore: OrderStore

    @BeforeEach
    fun setUp() {
        orderStore = OrderStore()
        orderStore.clear()
    }

    @Nested
    inner class GetOrderByIdTest {

        @Test
        fun `should return null if order ID does not exist`() {
            val result = orderStore.getOrderById("nonexistent-id")
            result shouldBe null
        }

        @Test
        fun `should return order if ID exists`() {
            val order = Order(
                orderId = "1234",
                customerId = "customer1",
                product = "productA",
                quantity = 1,
                status = Status.RECEIVED
            )
            orderStore.addOrder(order)

            val result = orderStore.getOrderById("1234")
            result shouldBe order
        }
    }

    @Nested
    inner class GetAllOrdersTest {

        @Test
        fun `should return empty list when no orders are present`() {
            val result = orderStore.getAllOrders()
            result shouldBe emptyList()
        }

        @Test
        fun `should return all added orders`() {
            val order1 = Order("1234", "customer1", "productA", 1, Status.RECEIVED)
            val order2 = Order("5678", "customer2", "productB", 2, Status.PROCESSING)

            orderStore.addOrder(order1)
            orderStore.addOrder(order2)

            val result = orderStore.getAllOrders()
            result shouldBe listOf(order1, order2)
        }
    }
}
