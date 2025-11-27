package com.example.footballer.constants;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum ApiNotFoundMessage {
    NOT_FOUND_MESSAGE("log{INFO NOT FOUND BY ID -> %s}");

    private final String message;

    public String getMessage(Object... args) {
        return String.format(message, args);
    }
}
