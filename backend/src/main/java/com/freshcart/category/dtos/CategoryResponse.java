package com.freshcart.category.dtos;

import com.freshcart.category.Category;

import java.time.Instant;
import java.util.UUID;

public record CategoryResponse(
        UUID id,
        String name,
        String slug,
        String image,
        Instant createdAt,
        Instant updatedAt
) {
    public static CategoryResponse of(Category category) {
        return new CategoryResponse(category.getId(), category.getName(),category.getSlug(), category.getImage(), category.getCreatedAt(), category.getUpdatedAt());
    }

}
