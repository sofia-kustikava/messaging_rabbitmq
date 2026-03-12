package com.griddynamics.messaging.course.rabbitmq.sender.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomMessage implements Serializable {
    private UUID id;
    private String content;
    private String createdAt;
}
