package com.freshcart.order.dtos.outputs;

import java.util.UUID;

import com.freshcart.user.User;

public record OrderUser(
        UUID id,
        String name,
        String email,
        String phone) {

    public static OrderUser of(User user) {
        return new OrderUser(user.getId(), user.getName(), user.getEmail(), user.getPhone());
    }
}
