package com.freshcart.common;

import java.util.List;

public record ApiListResponse<T>(int results, List<T> data) {
    public static <T> ApiListResponse<T> of(List<T> data)
        {
        return new ApiListResponse<T>(data.size(),data);
        }
}
