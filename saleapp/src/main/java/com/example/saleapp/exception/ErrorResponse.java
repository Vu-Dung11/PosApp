package com.example.saleapp.exception;


import lombok.AllArgsConstructor;
import lombok.Setter;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
public class ErrorResponse {
    private String timestamp;
    private String message;
    private Map<String,String> detail;

    public ErrorResponse(String message, Map<String, String> detail) {
        this.timestamp = LocalDateTime.now().toString();
        this.message = message;
        this.detail = detail;
    }
}
