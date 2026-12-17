package com.freshcart.product.dtos;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

import com.freshcart.brand.dtos.BrandResponse;
import com.freshcart.category.dtos.CategoryResponse;
import com.freshcart.product.Product;
import com.freshcart.subcategory.dtos.SubCategoryResponse;

public record ProductResponse(
        UUID id,
        String title,
        String slug,
        String description,
        String imageCover,
        List<String> images,
        BigDecimal price,
        Integer quantity,
        Integer sold,
        Double ratingsAverage,
        Integer ratingsQuantity,
        Instant createdAt,
        Instant updatedAt,
        CategoryResponse category,
        BrandResponse brand,
        List<SubCategoryResponse> subcategory

) {
    public static ProductResponse of(Product product) {
        return new ProductResponse(product.getId(), product.getTitle(), product.getSlug(), product.getDescription(),
                product.getImagecover(),
                List.copyOf(product.getImages()), product.getPrice(), product.getQuantity(), product.getSold(),
                product.getRatingsaverage(),
                product.getRatingsquantity(), product.getCreatedAt(), product.getUpdatedAt(),
                CategoryResponse.of(product.getCategory()), BrandResponse.of(product.getBrand()),
                product.getSubcategories().stream().map(SubCategoryResponse::of).toList());

    }

}
