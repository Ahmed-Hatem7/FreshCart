package com.freshcart.category.dtos;

import jakarta.validation.constraints.NotBlank;

public record CreateCategoryRequest(
        @NotBlank(message = "Category name is required")
        String name,

        @NotBlank(message = "Category image is required")
        String image
) {
}
