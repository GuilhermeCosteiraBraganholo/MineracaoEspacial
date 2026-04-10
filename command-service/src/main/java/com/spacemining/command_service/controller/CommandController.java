package com.spacemining.command_service.controller;

import com.spacemining.command_service.dto.CommandRequest;
import com.spacemining.command_service.dto.CommandResponse;
import com.spacemining.command_service.service.CommandProducerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/command")
public class CommandController {

    private final CommandProducerService commandProducerService;

    public CommandController(CommandProducerService commandProducerService) {
        this.commandProducerService = commandProducerService;
    }

    @PostMapping
    public ResponseEntity<CommandResponse> sendCommand(@RequestBody CommandRequest request) {
        if (request == null || request.getCommand() == null || request.getCommand().isBlank()) {
            return ResponseEntity.badRequest().body(new CommandResponse("Invalid command", null));
        }

        commandProducerService.sendCommand(request.getCommand());
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(new CommandResponse("Command received", request.getCommand()));
    }
}
