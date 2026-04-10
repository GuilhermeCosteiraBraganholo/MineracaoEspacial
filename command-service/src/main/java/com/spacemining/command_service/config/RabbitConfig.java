package com.spacemining.command_service.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String COMMAND_QUEUE = "mining.command.queue";

    @Bean
    public Queue commandQueue() {
        return new Queue(COMMAND_QUEUE, true);
    }
}
