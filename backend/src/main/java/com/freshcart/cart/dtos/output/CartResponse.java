package com.freshcart.cart.dtos.output;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.freshcart.cart.Cart;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record CartResponse(
                String status,
                String message,
                int numOfCartItems,
                UUID cartId,
                CartData data) {
        public static CartResponse of(Cart cart, String message) {
                List<CartProductItem> products = cart.getItems().stream()
                                .map(CartProductItem::of).toList();

                BigDecimal totalPrice = cart.getItems().stream()
                                .map(item -> item.getPrice().multiply(BigDecimal.valueOf(item.getCount())))
                                .reduce(BigDecimal.ZERO, BigDecimal::add);

                CartData cartdata = new CartData(cart.getId(), products, totalPrice);
                return new CartResponse("success", message, products.size(), cart.getId(), cartdata);

        }

}
