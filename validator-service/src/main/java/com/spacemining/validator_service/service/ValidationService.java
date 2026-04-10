package com.spacemining.validator_service.service;

import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class ValidationService {

    private static final Set<String> ALLOWED_COMMANDS = Set.of("LEFT", "RIGHT", "UP", "DOWN", "START", "STOP");

    public boolean isValid(String command) {
        return command != null && !command.isBlank() && ALLOWED_COMMANDS.contains(command.toUpperCase());
    }
}
