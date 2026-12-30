package com.nihongopuq.identity_server.common;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL) // khi kết quả trả ra bị null thì nó không hiển thị
public record ApiResponse<T>(
        int code,
        String message,
        T result
) {
    public static <T> ApiResponse<T> success(T result) {
        return new ApiResponse<>(1000, "Thành công", result);
    }

    public static <T> ApiResponse<T> errorListDataMessages(int code, String message, T result) {
        return new ApiResponse<>(code, message, result);
    }

    public static <T> ApiResponse<T> error(int code, String message) {
        return new ApiResponse<>(code, message, null);
    }
}
