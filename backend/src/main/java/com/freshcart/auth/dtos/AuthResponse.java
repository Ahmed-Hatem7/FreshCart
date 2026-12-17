package com.freshcart.auth.dtos;

public record AuthResponse(
        String message,
        AuthUser user,
        String token

) {

}
