package com.freshcart.subcategory;

import java.util.List;
import java.util.Locale;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.freshcart.category.Category;
import com.freshcart.category.CategoryRepository;
import com.freshcart.category.dtos.CreateCategoryRequest;
import com.freshcart.exception.DuplicateResourceException;
import com.freshcart.exception.ResourceNotFoundException;
import com.freshcart.subcategory.dtos.CreateSubCategoryRequest;
import com.freshcart.subcategory.dtos.SubCategoryResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SubCategoryService {
    private final SubCategoryRepository subCategoryRepository;
    private final CategoryRepository categoryRepository;

    @Transactional(readOnly = true)
    public List<SubCategoryResponse> getAllSubCategories(UUID categoryId) {
        if (categoryId != null) {
            return subCategoryRepository.findByCategoryId(categoryId).stream().map(SubCategoryResponse::of).toList();
        } else {
            return subCategoryRepository.findAll().stream().map(SubCategoryResponse::of).toList();
        }
    }

    @Transactional(readOnly = true)

    public SubCategoryResponse getSubCategoryByID(UUID id) {
        return subCategoryRepository.findById(id).map(SubCategoryResponse::of)
                .orElseThrow(() -> new ResourceNotFoundException("SubCategory not found"));

    }

    @Transactional
    public SubCategoryResponse createSubCategory(CreateSubCategoryRequest createSubCategoryRequest) {
        if (subCategoryRepository.existsByNameIgnoreCase(createSubCategoryRequest.name().trim())) {
            throw new DuplicateResourceException("A subcategory with this name already exists");
        }
        Category category = categoryRepository.findById(createSubCategoryRequest.categoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        SubCategory subCategory = SubCategory.builder().name(createSubCategoryRequest.name().trim()).category(category)
                .slug(toSlug(createSubCategoryRequest.name().trim())).build();
        SubCategory saved = subCategoryRepository.saveAndFlush(subCategory);
        return SubCategoryResponse.of(saved);

    }

    private String toSlug(String name) {
        return name.trim().toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]+", "-").replaceAll("^-|-$", "");
    }

}
