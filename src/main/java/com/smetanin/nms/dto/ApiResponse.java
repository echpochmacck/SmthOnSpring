package com.smetanin.nms.dto;

public record ApiResponse<T>(ApiBody<T> body) {

    public static <T> ApiResponse<T> of(T data) {
        return new ApiResponse<>(new ApiBody<>(data));
    }

//    public static <T> ApiResponse<T> of(T data) {
//        return new ApiResponse<>(new ApiBody<>(data));
//    }
}
