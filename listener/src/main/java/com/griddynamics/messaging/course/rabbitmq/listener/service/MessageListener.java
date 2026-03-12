package com.griddynamics.messaging.course.rabbitmq.listener.service;

import com.griddynamics.messaging.course.rabbitmq.listener.config.RabbitMQListenerConfig;
import com.griddynamics.messaging.course.rabbitmq.listener.dto.CustomMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class MessageListener {

    @RabbitListener(queues = RabbitMQListenerConfig.QUEUE_NAME)
    public void receiveMessage(CustomMessage message) {
        log.info("--- message received ---");
        log.info("id: {}", message.getId());
        log.info("content: {}", message.getContent());
        log.info("created at: {}", message.getCreatedAt());
    }

}
