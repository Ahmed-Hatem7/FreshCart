package com.freshcart.order.dtos.outputs;

public record CheckoutSessionResponse(
        String status,
        SessionData session

) {
    public record SessionData(
            String url,
            String successUrl,
            String cancelUrl) {
    }

}
