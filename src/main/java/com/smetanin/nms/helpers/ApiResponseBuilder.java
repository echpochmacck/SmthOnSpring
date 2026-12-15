package com.smetanin.nms.helpers;

import com.smetanin.nms.dto.ApiResponse;
import org.springframework.http.ResponseEntity;

public class ApiResponseBuilder {
    public static <T> ResponseEntity<ApiResponse<T>> ok(T data) {
        return ResponseEntity.ok(ApiResponse.of(data));
    }
}
