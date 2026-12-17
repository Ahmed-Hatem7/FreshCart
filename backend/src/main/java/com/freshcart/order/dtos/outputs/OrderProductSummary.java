package com.freshcart.order.dtos.outputs;

import java.util.List;
import java.util.UUID;

import com.freshcart.brand.dtos.BrandResponse;
import com.freshcart.category.dtos.CategoryResponse;
import com.freshcart.product.Product;
import com.freshcart.subcategory.dtos.SubCategoryResponse;

public record OrderProductSummary(
        UUID id,
        String title,
        String imageCover,
        Double ratingsAverage,
        Integer ratingsQuantity,
        CategoryResponse category,
        BrandResponse brand,
        List<SubCategoryResponse> subcategory) {

    public static OrderProductSummary of(Product product) {
        return new OrderProductSummary(product.getId(),
                product.getTitle(), product.getImagecover(),
                product.getRatingsaverage(),
                product.getRatingsquantity(),
                CategoryResponse.of(product.getCategory()),
                BrandResponse.of(product.getBrand()),
                product.getSubcategories().stream().map(SubCategoryResponse::of).toList());
    }

}
