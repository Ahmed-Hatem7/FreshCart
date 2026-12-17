package com.freshcart.subcategory.dtos;

import java.util.UUID;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateSubCategoryRequest(
        @NotBlank(message = "SubCategory name is required") String name,

        @NotNull(message = "Category is required") UUID categoryId

) {

}
