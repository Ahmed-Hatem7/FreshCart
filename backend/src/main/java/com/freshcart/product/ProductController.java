package com.freshcart.product;

import java.util.UUID;

import org.springframework.http.HttpStatus;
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
import com.freshcart.product.dtos.CreateProductRequest;
import com.freshcart.product.dtos.ProductResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping
    public ResponseEntity<ApiListResponse<ProductResponse>> getAllProducts(
            @RequestParam(required = false) UUID categoryId) {
        return ResponseEntity.ok(ApiListResponse.of(productService.getAllProducts(categoryId)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponse>> getProductByID(@PathVariable UUID id) {
        return ResponseEntity.ok(ApiResponse.of(productService.getProductById(id)));

    }

    @PostMapping
    public ResponseEntity<ApiResponse<ProductResponse>> createNewProduct(
            @Valid @RequestBody CreateProductRequest createProductRequest) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.of(productService.createNewProduct(createProductRequest)));

    }

}
