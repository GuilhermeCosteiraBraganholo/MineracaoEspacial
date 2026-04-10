package com.spacemining.validator_service.controller;

import com.spacemining.validator_service.dto.CommandRequest;
import com.spacemining.validator_service.service.ValidationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/validate")
public class ValidatorController {

    private final ValidationService validationService;

    public ValidatorController(ValidationService validationService) {
        this.validationService = validationService;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> validate(@RequestBody CommandRequest request) {
        boolean valid = validationService.isValid(request.getCommand());
        if (!valid) {
            return ResponseEntity.badRequest().body(Map.of(
                    "valid", false,
                    "message", "Invalid command"
            ));
        }

        return ResponseEntity.ok(Map.of(
                "valid", true,
                "message", "Valid command"
        ));
    }
}
