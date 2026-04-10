package com.spacemining.command_service.dto;

public class CommandResponse {

    private String message;
    private String command;

    public CommandResponse() {
    }

    public CommandResponse(String message, String command) {
        this.message = message;
        this.command = command;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getCommand() {
        return command;
    }

    public void setCommand(String command) {
        this.command = command;
    }
}
