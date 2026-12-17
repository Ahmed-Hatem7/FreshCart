package com.freshcart.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorResponse(
        String statusMsg,
        String message,
        Map<String, String> errors) {
    public static ErrorResponse fail(String message) {
        return new ErrorResponse("fail", message, null);
    }

    public static ErrorResponse fail(String message, Map<String, String> errors) {
        return new ErrorResponse("fail", message, errors);
    }

    public static ErrorResponse error(String message) {
        return new ErrorResponse("error", message, null);
    }
}