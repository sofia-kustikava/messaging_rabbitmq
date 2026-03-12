package com.griddynamics.messaging.course.rabbitmq.sender.service;

import com.griddynamics.messaging.course.rabbitmq.sender.dto.CustomMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

@Slf4j
@Service
@EnableScheduling
@RequiredArgsConstructor
public class MessageSender {
    private final RabbitTemplate rabbitTemplate;

    private final AtomicInteger messageCounter = new AtomicInteger(1);

    @Scheduled(fixedRate = 1000)
    public void sendMessage() {
        int currentNumber = messageCounter.getAndIncrement();

        CustomMessage message = CustomMessage.builder()
                .id(UUID.randomUUID())
                .content("Test message #" + currentNumber)
                .createdAt(LocalDateTime.now().format(DateTimeFormatter.ISO_DATE_TIME))
                .build();

        rabbitTemplate.convertAndSend("ha-exchange", "ha-routing-key", message);
        log.info("Sent object #{} with uuid {}", messageCounter, message.getId());
    }

}
