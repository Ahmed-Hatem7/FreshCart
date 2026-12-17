package com.freshcart.subcategory.dtos;

import java.time.Instant;
import java.util.UUID;
import com.freshcart.subcategory.SubCategory;

public record SubCategoryResponse(
        UUID id,
        String name,
        String slug,
        UUID categoryId,
        Instant createdAt,
        Instant updatedAt) {
    public static SubCategoryResponse of(SubCategory subCategory) {
        return new SubCategoryResponse(subCategory.getId(), subCategory.getName(), subCategory.getSlug(),
                subCategory.getCategory().getId(), subCategory.getCreatedAt(), subCategory.getUpdatedAt());
    }

}
