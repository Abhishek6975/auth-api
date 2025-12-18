package com.techpluse.dtos;

import java.time.OffsetDateTime;

public record ApiError(
        Integer status,
        String error,
        String message,
        String path,
        OffsetDateTime timestamp
) {

public static ApiError of(Integer status, String error, String message, String path){
    return new ApiError(status, error, message, path, OffsetDateTime.now());
}

}