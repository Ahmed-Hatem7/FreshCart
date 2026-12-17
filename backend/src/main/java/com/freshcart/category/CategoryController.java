package com.freshcart.category;

import com.freshcart.category.dtos.CategoryResponse;
import com.freshcart.category.dtos.CreateCategoryRequest;
import com.freshcart.common.ApiListResponse;
import com.freshcart.common.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping
    public ResponseEntity<ApiListResponse<CategoryResponse>> getCategories() {
        return ResponseEntity.ok(ApiListResponse.of(categoryService.getAllCategories()));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CategoryResponse>>
    createNewCategory(@Valid @RequestBody CreateCategoryRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.of(categoryService.createCategory(request)));


    }

}
