package com.exception;

public class BusinessRuleVoilationException extends RuntimeException {

    private final String violationCode;

    public BusinessRuleVoilationException(String violationCode, String message) {
        super(message);
        this.violationCode = violationCode;
    }

    public String getViolationCode() {
        return violationCode;
    }
}
