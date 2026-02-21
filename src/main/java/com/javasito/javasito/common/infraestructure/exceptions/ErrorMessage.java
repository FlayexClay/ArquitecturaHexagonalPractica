package com.javasito.javasito.common.infraestructure.exceptions;

import lombok.Data;

import java.util.HashMap;
import java.util.Map;

@Data
public class ErrorMessage {

    private String message;
    private String exception;
    private String path;
    private Map<String, String> errors;

    public ErrorMessage(String message, String exception, String path) {
        this.path = path;
        this.errors = new HashMap<>();
        this.exception = exception;
        this.message = message;
    }

    public ErrorMessage(String message, String exception, String path, Map<String, String> errors) {
        this.path = path;
        this.errors = errors;
        this.exception = exception;
        this.message = message;
    }


}
