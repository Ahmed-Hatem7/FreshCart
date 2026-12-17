package com.freshcart.auth.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
                @NotBlank(message = "Name is required") @Size(min = 3, max = 50, message = "Name must be between 3 and 50 characters") String name,

                @NotBlank(message = "Email is required") @Email(message = "Email is not valid") String email,
                @NotBlank(message = "Password is required") @Size(min = 6, message = "Password can't be less than 6 characters") String password,
                @NotBlank(message = "Re-Password is required") String rePassword,
                @NotBlank(message = "Phone is required") String phone) {

}
