package com.example.footballer.constants;


import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum ApiDataExistsMessage {

    DATA_ALREADY_EXISTS_INFO("log{DATA ALREADY EXISTS BY NAME -> %s}");

    private final String message;


    public String getMessage(Object... args) {
        return String.format(message,args);
    }
}
