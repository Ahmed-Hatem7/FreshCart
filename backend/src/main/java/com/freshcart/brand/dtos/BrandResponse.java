package com.freshcart.brand.dtos;

import com.freshcart.brand.Brand;

import java.time.Instant;
import java.util.UUID;

public record BrandResponse(
        UUID id,
        String name,
        String slug,
        String image,
        Instant createdAt,
        Instant updatedAt) {
    public static BrandResponse of(Brand brand) {
        return new BrandResponse(
                brand.getId(),
                brand.getName(),
                brand.getSlug(),
                brand.getImage(),
                brand.getCreatedAt(),
                brand.getUpdatedAt());
    }
}
