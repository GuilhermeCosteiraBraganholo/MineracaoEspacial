package com.spacemining.command_service.service;

import com.spacemining.command_service.config.RabbitConfig;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class CommandProducerService {

    private final RabbitTemplate rabbitTemplate;

    public CommandProducerService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendCommand(String command) {
        rabbitTemplate.convertAndSend(RabbitConfig.COMMAND_QUEUE, command);
    }
}
