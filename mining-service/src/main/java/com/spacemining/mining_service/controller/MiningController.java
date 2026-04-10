package com.spacemining.mining_service.controller;

import com.spacemining.mining_service.entity.CommandEntity;
import com.spacemining.mining_service.repository.CommandRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/mining")
public class MiningController {

    private final CommandRepository commandRepository;

    public MiningController(CommandRepository commandRepository) {
        this.commandRepository = commandRepository;
    }

    @GetMapping("/commands")
    public List<CommandEntity> listCommands() {
        return commandRepository.findAll();
    }
}
