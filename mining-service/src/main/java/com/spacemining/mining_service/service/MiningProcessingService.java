package com.spacemining.mining_service.service;

import com.spacemining.mining_service.entity.CommandEntity;
import com.spacemining.mining_service.repository.CommandRepository;
import org.springframework.stereotype.Service;

@Service
public class MiningProcessingService {

    private final CommandRepository commandRepository;

    public MiningProcessingService(CommandRepository commandRepository) {
        this.commandRepository = commandRepository;
    }

    public CommandEntity save(String commandText) {
        CommandEntity entity = new CommandEntity();
        entity.setCommand(commandText);
        entity.setStatus("CREATED");
        return commandRepository.save(entity);
    }

    public void markProcessed(CommandEntity entity) {
        entity.setStatus("PROCESSED");
        commandRepository.save(entity);
    }
}
