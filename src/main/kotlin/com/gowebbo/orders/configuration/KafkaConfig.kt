package com.gowebbo.orders.configuration

import org.apache.kafka.clients.admin.NewTopic
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class KafkaConfig {

    @Bean
    fun orderPlacedTopic(): NewTopic =
        NewTopic("order-placed", 5, 1)

    @Bean
    fun orderConfirmedTopic(): NewTopic =
        NewTopic("order-confirmed", 5, 1)
}