package com.freshcart.order.dtos.inputs;

import jakarta.validation.constraints.NotBlank;

public record ShippingAddressRequest(
        @NotBlank String details,
        @NotBlank String phone,
        @NotBlank String city) {

}
