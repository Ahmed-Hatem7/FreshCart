package com.freshcart.cart.dtos.inputs;

import java.util.UUID;

import jakarta.validation.constraints.NotNull;

public record AddToCartRequest(

        @NotNull UUID productId

) {

}
