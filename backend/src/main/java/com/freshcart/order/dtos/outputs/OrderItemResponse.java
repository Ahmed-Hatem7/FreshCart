package com.freshcart.order.dtos.outputs;

import java.math.BigDecimal;
import java.util.UUID;

import com.freshcart.order.OrderItem;

public record OrderItemResponse(
        UUID id,
        Integer count,
        BigDecimal price,
        OrderProductSummary product) {

    public static OrderItemResponse of(OrderItem item) {
        return new OrderItemResponse(item.getId(), item.getCount(), item.getPrice(),
                OrderProductSummary.of(item.getProduct()));
    }

}
