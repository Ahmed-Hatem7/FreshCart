package com.freshcart.order.dtos.outputs;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

import com.freshcart.order.Order;
import com.freshcart.order.dtos.inputs.ShippingAddressRequest;

public record OrderResponse(
        UUID id,
        BigDecimal taxPrice,
        BigDecimal shippingPrice,
        BigDecimal totalOrderPrice,
        String paymentMethodType,
        Boolean isPaid,
        Boolean isDelivered,
        OrderUser user,
        List<OrderItemResponse> cartItems,
        ShippingAddressRequest shippingAddress,
        Instant createdAt,
        Instant updatedAt) {

    public static OrderResponse of(Order order) {
        return new OrderResponse(order.getId(), order.getTaxPrice(), order.getShippingPrice(),
                order.getTotalOrderPrice(), order.getPaymentMethodType().name(), order.getIsPaid(),
                order.getIsDelivered(), OrderUser.of(order.getUser()),
                order.getItems().stream().map(OrderItemResponse::of).toList(),
                order.getShippingAddress() != null
                        ? new ShippingAddressRequest(order.getShippingAddress().getDetails(),
                                order.getShippingAddress().getPhone(), order.getShippingAddress().getCity())
                        : null,
                order.getCreatedAt(), order.getUpdatedAt());
    }
}
