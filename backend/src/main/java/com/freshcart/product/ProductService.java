package com.freshcart.product;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.freshcart.brand.Brand;
import com.freshcart.brand.BrandRepository;
import com.freshcart.category.Category;
import com.freshcart.category.CategoryRepository;
import com.freshcart.exception.DuplicateResourceException;
import com.freshcart.exception.ResourceNotFoundException;
import com.freshcart.product.dtos.CreateProductRequest;
import com.freshcart.product.dtos.ProductResponse;
import com.freshcart.subcategory.SubCategory;
import com.freshcart.subcategory.SubCategoryRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final BrandRepository brandRepository;
    private final SubCategoryRepository subCategoryRepository;

    @Transactional(readOnly = true)
    public List<ProductResponse> getAllProducts(UUID categoryId) {
        if (categoryId != null) {
            return productRepository.findByCategoryId(categoryId).stream().map(ProductResponse::of).toList();
        } else {
            return productRepository.findAll().stream().map(ProductResponse::of).toList();
        }
    }

    @Transactional(readOnly = true)
    public ProductResponse getProductById(UUID id) {
        return productRepository.findById(id).map(ProductResponse::of)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
    }

    @Transactional
    public ProductResponse createNewProduct(CreateProductRequest request) {
        if (productRepository.existsByTitleIgnoreCase(request.title().trim())) {
            throw new DuplicateResourceException("Product with title " + request.title() + " already exists");
        }
        Category category = categoryRepository.findById(request.categoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category doesn't exist"));

        Brand brand = brandRepository.findById(request.brandId())
                .orElseThrow(() -> new ResourceNotFoundException("Brand doesn't exist"));

        List<SubCategory> subCategories = new ArrayList<>(); // 1. Default to empty list if none sent
        if (request.subcategoryIds() != null && !request.subcategoryIds().isEmpty()) {
            Set<UUID> uniqueIds = Set.copyOf(request.subcategoryIds()); // 2. Remove duplicate IDs (e.g. [id1, id1] →
                                                                        // {id1})
            subCategories = subCategoryRepository.findAllById(uniqueIds); // 3. Fetch all matching rows in 1 SQL query
            if (subCategories.size() != uniqueIds.size()) { // 4. Asked for 2 IDs, DB only found 1 → missing ID!
                throw new ResourceNotFoundException("One or more subcategories not found");
            }
        }

        Product product = Product.builder().brand(brand).category(category).description(request.description().trim())
                .imagecover(request.imageCover()).price(request.price())
                .images(request.images() != null ? new ArrayList<>(request.images()) : new ArrayList<>())
                .quantity(request.quantity()).title(request.title().trim()).slug(toSlug(request.title()))
                .subcategories(subCategories).build();
        return ProductResponse.of(productRepository.saveAndFlush(product));

    }

    private String toSlug(String name) {
        return name.trim().toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]+", "-").replaceAll("^-|-$", "");
    }

}
