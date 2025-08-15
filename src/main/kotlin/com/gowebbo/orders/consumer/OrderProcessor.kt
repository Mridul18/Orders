package com.gowebbo.orders.consumer

import com.gowebbo.orders.model.OrderRequest
import com.gowebbo.orders.model.OrderStore
import com.gowebbo.orders.model.Status.RECEIVED
import org.slf4j.Logger
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.stereotype.Component
import java.util.*


@Component
class OrderProcessor(
    private val orderStore: OrderStore,
    private val kafkaTemplate: KafkaTemplate<String, Any>,
    private val logger: Logger
) {
    @KafkaListener(topics = ["order-placed"], groupId = "order-group")
    fun consume(orderRequest: OrderRequest) {
        logger.info("Received order request from Kafka Topic: $orderRequest")

        val orderId = UUID.randomUUID().toString()
        logger.info("Generated order ID: $orderId for order request: $orderRequest")

        val order = orderRequest.toOrder(orderId, RECEIVED)
        orderStore.addOrder(order)
        logger.info("Order stored with ID: $orderId")

        try {
            kafkaTemplate.send("order-confirmed", order)
            logger.info("Order confirmation sent to Kafka: {}", order)
        } catch (ex: Exception) {
            logger.error("Failed to send order confirmation for {}: {}", order, ex.message, ex)
        }
    }
}
