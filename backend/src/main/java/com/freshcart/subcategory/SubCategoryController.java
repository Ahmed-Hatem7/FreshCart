package com.freshcart.subcategory;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.freshcart.common.ApiListResponse;
import com.freshcart.common.ApiResponse;
import com.freshcart.subcategory.dtos.CreateSubCategoryRequest;
import com.freshcart.subcategory.dtos.SubCategoryResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/subcategories")
@RequiredArgsConstructor
public class SubCategoryController {
    private final SubCategoryService subCategoryService;

    @GetMapping
    public ResponseEntity<ApiListResponse<SubCategoryResponse>> getAllSubcategories(
            @RequestParam(required = false) UUID categoryId) {
        return ResponseEntity.ok(ApiListResponse.of(subCategoryService.getAllSubCategories(categoryId)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SubCategoryResponse>> getSubCategoryByID(@PathVariable UUID id) {
        return ResponseEntity.ok(ApiResponse.of(subCategoryService.getSubCategoryByID(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<SubCategoryResponse>> createSubCategory(
            @Valid @RequestBody CreateSubCategoryRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.of(subCategoryService.createSubCategory(request)));

    }

}
