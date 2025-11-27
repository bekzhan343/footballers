package com.example.footballer.constants;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum ApiLogMessage {

    CURRENT_METHOD_NAME("log{CURRENT METHOD NAME -> {}}");

    private final String message;

    public String getMessage(Object... args){
        return String.format(message, args);
    }

}
