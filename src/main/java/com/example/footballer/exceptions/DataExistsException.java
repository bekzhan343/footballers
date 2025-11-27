package com.example.footballer.exceptions;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class DataExistsException extends RuntimeException {
    public DataExistsException(String message) {
        super(message);
    }
}
