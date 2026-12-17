package com.freshcart.cart.dtos.output;

import java.math.BigDecimal;
import java.util.UUID;

import com.freshcart.cart.CartItem;

public record CartProductItem(
        UUID id,
        Integer count,
        BigDecimal price,
        CartProductSummary product

) {
    public static CartProductItem of(CartItem item) {
        return new CartProductItem(item.getId(),
                item.getCount(), item.getPrice(), CartProductSummary.of(item.getProduct()));

    }

}
