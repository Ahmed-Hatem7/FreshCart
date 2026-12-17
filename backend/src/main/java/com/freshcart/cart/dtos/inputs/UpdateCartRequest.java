package com.freshcart.cart.dtos.inputs;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record UpdateCartRequest(
        @NotNull @Min(0) Integer count) {

}
