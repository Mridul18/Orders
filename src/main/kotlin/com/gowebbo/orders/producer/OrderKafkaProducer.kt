package com.gowebbo.orders.producer

import com.gowebbo.orders.model.OrderRequest
import org.slf4j.Logger
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.stereotype.Component

@Component
class OrderKafkaProducer(
    private val kafkaTemplate: KafkaTemplate<String, Any>,
    private val logger: Logger
) {
    fun sendOrder(orderRequest: OrderRequest) {
        try {
            kafkaTemplate.send("order-placed", orderRequest)
            logger.info("Order request sent to Kafka Topic: $orderRequest")
        } catch (ex: Exception) {
            logger.error("Failed to send order request for {}: {}", orderRequest, ex.message, ex)
        }
    }
}

