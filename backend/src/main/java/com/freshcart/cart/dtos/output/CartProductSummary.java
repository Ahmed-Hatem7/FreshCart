package com.freshcart.cart.dtos.output;

import java.util.List;
import java.util.UUID;
import com.freshcart.brand.dtos.BrandResponse;
import com.freshcart.category.dtos.CategoryResponse;
import com.freshcart.product.Product;
import com.freshcart.subcategory.dtos.SubCategoryResponse;

public record CartProductSummary(
        UUID id,
        String title,
        Integer quantity,
        String imageCover,
        CategoryResponse category,
        BrandResponse brand,
        List<SubCategoryResponse> subcategory,
        Double ratingsAverage

) {
    public static CartProductSummary of(Product product) {
        return new CartProductSummary(
                product.getId(),
                product.getTitle(),
                product.getQuantity(),
                product.getImagecover(),
                CategoryResponse.of(product.getCategory()),
                BrandResponse.of(product.getBrand()),
                product.getSubcategories().stream().map(SubCategoryResponse::of).toList(),
                product.getRatingsaverage());
    }

}
