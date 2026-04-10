package com.spacemining.mining_service.service;

import com.spacemining.mining_service.config.RabbitConfig;
import com.spacemining.mining_service.entity.CommandEntity;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class CommandListener {

    private final MiningProcessingService miningProcessingService;

    public CommandListener(MiningProcessingService miningProcessingService) {
        this.miningProcessingService = miningProcessingService;
    }

    @RabbitListener(queues = RabbitConfig.COMMAND_QUEUE)
    public void receiveCommand(String command) {
        CommandEntity entity = miningProcessingService.save(command);
        miningProcessingService.markProcessed(entity);
        System.out.println("Mining Service processed command: " + command);
    }
}
