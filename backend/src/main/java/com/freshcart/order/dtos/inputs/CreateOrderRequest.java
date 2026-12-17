package com.freshcart.order.dtos.inputs;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record CreateOrderRequest(
        @NotNull @Valid ShippingAddressRequest shippingAddress) {

}
