package com.libraryseat.exception;

@SuppressWarnings("serial")
public class SeatOperationException extends RuntimeException {
    public SeatOperationException(String message) {
        super(message);
    }
}