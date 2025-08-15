package com.gowebbo.orders.controller

import com.gowebbo.orders.model.Order
import com.gowebbo.orders.model.OrderRequest
import com.gowebbo.orders.model.Orders
import com.gowebbo.orders.model.Status
import com.gowebbo.orders.service.OrderService
import com.gowebbo.orders.validator.OrderValidator
import io.kotest.matchers.shouldBe
import io.mockk.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Nested
import org.slf4j.Logger
import kotlin.test.Test

class OrderControllerTest {

    private lateinit var orderValidator: OrderValidator
    private lateinit var orderService: OrderService
    private lateinit var logger: Logger
    private lateinit var orderController: OrderController

    @BeforeEach
    fun setUp() {
        orderValidator = mockk()
        logger = mockk(relaxed = true)
        orderService = mockk(relaxed = true)
        orderController = OrderController(orderValidator, orderService, logger)
    }

    @Nested
    inner class PlaceOrderTestRequest {

        @Test
        fun `should call validator exactly once to validate order`() {
            val orderRequest = OrderRequest("1234", "product1", 1)
            every { orderValidator.validateOrderRequest(any()) } returns Unit

            orderController.placeOrder(orderRequest)

            verify(exactly = 1) { orderValidator.validateOrderRequest(orderRequest) }
            confirmVerified(orderValidator)
        }

        @Test
        fun `should catch IllegalArgumentException and return error response with BAD_REQUEST`() {
            val errorMessage = "Customer ID cannot be blank"
            val orderRequest = OrderRequest("", "product1", 1)
            every { orderValidator.validateOrderRequest(any()) } throws IllegalArgumentException(errorMessage)

            val response = orderController.placeOrder(orderRequest)

            response.statusCode.value() shouldBe 400
            response.body shouldBe "Error placing order: $errorMessage"
        }

        @Test
        fun `should call order service to place order and return 200 OK`() {
            val orderRequest = OrderRequest("1234", "product1", 1)
            every { orderValidator.validateOrderRequest(any()) } returns Unit

            val response = orderController.placeOrder(orderRequest)

            verify(exactly = 1) { orderService.placeOrder(orderRequest) }
            response.statusCode.value() shouldBe 200
        }
    }

    @Nested
    inner class GetOrdersTest {

        @Test
        fun `should return all orders when customerId is not provided`() {
            val orders: Orders = listOf(
                Order("o1", "c1", "product1", 2, Status.PROCESSING),
                Order("o2", "c2", "product2", 3, Status.PROCESSING),
            )
            every { orderService.getAllOrders() } returns orders

            val response = orderController.getOrders(null)

            response.statusCode.value() shouldBe 200
            response.body shouldBe listOf(
                Order("o1", "c1", "product1", 2, Status.PROCESSING),
                Order("o2", "c2", "product2", 3, Status.PROCESSING)
            )

            verify(exactly = 1) { orderService.getAllOrders() }
        }

        @Test
        fun `should return filtered orders when customerId is provided`() {
            val orders: Orders = listOf(
                Order("o1", "c1", "product1", 2, Status.PROCESSING),
                Order("o2", "c2", "product2", 3, Status.PROCESSING),
                Order("o3", "c1", "product3", 5, Status.PROCESSING)
            )
            every { orderService.getAllOrders() } returns orders

            val response = orderController.getOrders("c1")

            response.statusCode.value() shouldBe 200
            response.body shouldBe listOf(
                Order("o1", "c1", "product1", 2, Status.PROCESSING),
                Order("o3", "c1", "product3", 5, Status.PROCESSING)
            )
        }
    }

}
