package com.freshcart.brand;

import java.util.List;
import java.util.Locale;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.freshcart.brand.dtos.BrandResponse;
import com.freshcart.brand.dtos.CreateBrandRequest;
import com.freshcart.exception.DuplicateResourceException;
import com.freshcart.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BrandService {

    private final BrandRepository brandRepository;

    @Transactional(readOnly = true)
    public List<BrandResponse> getAllBrands() {
        return brandRepository.findAll().stream()
                .map(BrandResponse::of).toList();

    }

    @Transactional(readOnly = true)

    public BrandResponse getBrandByID(UUID id) {

        return brandRepository.findById(id).map(BrandResponse::of)
                .orElseThrow(() -> new ResourceNotFoundException("Brand not found"));

    }

    @Transactional
    public BrandResponse createBrand(CreateBrandRequest request) {
        if (brandRepository.existsByNameIgnoreCase(request.name().trim())) {
            throw new DuplicateResourceException("Brand Already Exists");
        }

        Brand brand = Brand.builder()
                .name(request.name().trim()).slug(toSlug(request.name())).image(request.image().trim()).build();

        Brand saved = brandRepository.saveAndFlush(brand);
        return BrandResponse.of(saved);

    }

    private String toSlug(String name) {
        return name.trim().toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]+", "-").replaceAll("^-|-$", "");
    }

}
