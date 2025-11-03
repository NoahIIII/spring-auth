package com.noah.demo.exceptions;

public class FieldValidationException extends RuntimeException {
    private final String field;
    private final String errorMessage;

    public FieldValidationException(String field, String errorMessage) {
        super(errorMessage);
        this.field = field;
        this.errorMessage = errorMessage;
    }

    public String getField() {
        return field;
    }

    @Override
    public String getMessage() {
        return errorMessage;
    }
}
