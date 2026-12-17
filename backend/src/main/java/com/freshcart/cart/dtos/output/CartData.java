package com.freshcart.cart.dtos.output;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record CartData(
        UUID id,
        List<CartProductItem> products,
        BigDecimal totalCartPrice

) {

}
