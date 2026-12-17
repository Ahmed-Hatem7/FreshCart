package com.freshcart.brand;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.freshcart.brand.dtos.BrandResponse;
import com.freshcart.brand.dtos.CreateBrandRequest;
import com.freshcart.common.ApiListResponse;
import com.freshcart.common.ApiResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/brands")
@RequiredArgsConstructor
public class BrandController {
    private final BrandService brandService;

    @GetMapping

    public ResponseEntity<ApiListResponse<BrandResponse>> getAllBrands() {
        return ResponseEntity.ok(ApiListResponse.of(brandService.getAllBrands()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BrandResponse>> getBrandByID(@PathVariable UUID id) {
        return ResponseEntity.ok(ApiResponse.of(brandService.getBrandByID(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<BrandResponse>> createBrand(@Valid @RequestBody CreateBrandRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.of(brandService.createBrand(request)));
    }

}
