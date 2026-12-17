package com.freshcart.brand.dtos;

import jakarta.validation.constraints.NotBlank;

public record CreateBrandRequest(
        @NotBlank(message = "name is required") String name,

        @NotBlank(message = "image is required") String image) {

}
