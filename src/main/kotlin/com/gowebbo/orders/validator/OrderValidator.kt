package com.gowebbo.orders.validator

import com.gowebbo.orders.model.OrderRequest
import org.springframework.stereotype.Component

@Component
class OrderValidator {

    fun validateOrderRequest(orderRequest: OrderRequest) {
        if (orderRequest.customerId.isBlank()) {
            throw IllegalArgumentException("Customer ID cannot be blank")
        }
        if (orderRequest.product.isBlank()) {
            throw IllegalArgumentException("Product cannot be blank")
        }
        if (orderRequest.quantity <= 0) {
            throw IllegalArgumentException("Quantity must be greater than zero")
        }
    }
}