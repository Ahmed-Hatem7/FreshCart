package com.freshcart.common;

public record ApiResponse<T>(String status, String message, T data) {

    public static <T> ApiResponse<T> of(T data){
        return new ApiResponse<>("success", null, data);
    }
   }



