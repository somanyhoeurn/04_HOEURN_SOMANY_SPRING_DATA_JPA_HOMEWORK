package com.kshrd.springdatajpahomework.base;


import com.kshrd.springdatajpahomework.dto.response.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;

public class BaseController {

    protected ResponseEntity<ApiResponse<Object>> responseForDelete(String message) {
        return ResponseEntity.ok(ApiResponse.builder()
                .status(HttpStatus.OK)
                .message(message)
                .instant(LocalDateTime.now())
                .build());
    }

    protected <T> ResponseEntity<ApiResponse<T>> response(String message, T payload) {
        ApiResponse<T> apiResponse = ApiResponse.<T>builder()
                .status(HttpStatus.OK)
                .message(message)
                .payload(payload)
                .instant(LocalDateTime.now())
                .build();
        return ResponseEntity.ok(apiResponse);
    }

    protected <T> ResponseEntity<ApiResponse<T>> createResponse(String message, HttpStatus httpStatus, T payload) {
        ApiResponse<T> apiResponse = ApiResponse.<T>builder()
                .status(httpStatus)
                .message(message)
                .payload(payload)
                .instant(LocalDateTime.now())
                .build();
        return ResponseEntity.status(httpStatus).body(apiResponse);
    }

}
