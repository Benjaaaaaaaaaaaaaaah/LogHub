package com.example.Actividad12.config;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class BaseResponse<T> {

    private T data;
    private String message;
    private boolean success;

    public static <T> BaseResponse<T> ok(T data, String message) {
        return BaseResponse.<T>builder()
                .data(data)
                .message(message)
                .success(true)
                .build();
    }

    public static <T> BaseResponse<T> noContent(String message) {
        return BaseResponse.<T>builder()
                .data(null)
                .message(message)
                .success(true)
                .build();
    }
}
