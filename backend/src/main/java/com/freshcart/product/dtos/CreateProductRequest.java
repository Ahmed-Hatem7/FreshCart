package com.freshcart.product.dtos;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record CreateProductRequest(
        @NotBlank(message = "Product title can't be blank") String title,
        @NotBlank(message = "Description can't be blank") String description,
        @NotNull @PositiveOrZero Integer quantity,
        @NotNull @Positive BigDecimal price,
        @NotBlank(message = "Image URL can't be blank") String imageCover,
        List<String> images,
        @NotNull(message = "Category can't be blank") UUID categoryId,
        @NotNull(message = "Brand can't be blank") UUID brandId,
        List<UUID> subcategoryIds) {

}
