package com.freshcart.auth.dtos;

import java.util.UUID;

import com.freshcart.user.User;

public record AuthUser(
        UUID id,
        String name,
        String email,
        String role) {

    public static AuthUser of(User user) {
        return new AuthUser(user.getId(), user.getName(), user.getEmail(), user.getRole().name());

    }

}
