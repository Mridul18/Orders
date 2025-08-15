package com.gowebbo.orders.controller

import com.gowebbo.orders.model.OrderRequest
import com.gowebbo.orders.model.Orders
import com.gowebbo.orders.service.OrderService
import com.gowebbo.orders.validator.OrderValidator
import org.slf4j.Logger
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/orders")
class OrderController(
    private val orderValidator: OrderValidator,
    private val orderService: OrderService,
    private val logger: Logger
) {

    @PostMapping
    fun placeOrder(@RequestBody orderRequest: OrderRequest): ResponseEntity<String> {
        logger.info("Received order request: {}", orderRequest)

        return try {
            orderValidator.validateOrderRequest(orderRequest)
            orderService.placeOrder(orderRequest)
            logger.info("Order placed successfully: {}", orderRequest)
            ResponseEntity.ok("Order placed successfully")
        } catch (e: IllegalArgumentException) {
            logger.error("Validation failed for order: {} - {}", orderRequest, e.message)
            ResponseEntity.badRequest().body("Error placing order: ${e.message}")
        }
    }

    @GetMapping
    fun getOrders(@RequestParam(required = false) customerId: String?): ResponseEntity<Orders> {
        logger.info(
            if (customerId != null) "Fetching orders for customerId={}" else "Fetching all orders",
            customerId
        )

        val orders = orderService.getAllOrders()
        val filteredOrders = customerId?.let { id -> orders.filter { it.customerId == id } } ?: orders

        return ResponseEntity.ok(filteredOrders)
    }
}
