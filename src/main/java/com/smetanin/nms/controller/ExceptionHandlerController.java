package com.smetanin.nms.controller;

import com.smetanin.nms.dto.ApiError;
import com.smetanin.nms.dto.ApiResponse;
import com.smetanin.nms.exception.NotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionHandlerController {
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiError> handleException(NotFoundException exc) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiError(400, "not found", exc.getMessage()));
    }
}
