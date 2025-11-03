package com.noah.demo.exceptions;

public class NotFoundException extends RuntimeException {
    private int status;
    public int getStatus() {
        return status;
    }
    public void setStatus(int status) {
        this.status = status;
    }
    public NotFoundException(String message) {
        super(message);
        this.status = 404;
    }
    
}
