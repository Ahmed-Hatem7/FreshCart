package com.freshcart.category;

import com.freshcart.category.dtos.CategoryResponse;
import com.freshcart.category.dtos.CreateCategoryRequest;
import com.freshcart.exception.DuplicateResourceException;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;

    @Transactional(readOnly = true)
    public List<CategoryResponse> getAllCategories() {
        return categoryRepository.findAll().stream().map(CategoryResponse::of).toList();

    }

    @Transactional
    public CategoryResponse createCategory(CreateCategoryRequest request) {
        if (categoryRepository.existsByNameIgnoreCase(request.name().trim())) {
            throw new DuplicateResourceException("Category already exists");
        }
        Category category = Category.builder()
                .name(request.name().trim())
                .slug(toSlug(request.name()))
                .image(request.image().trim()).build();

        Category saved = categoryRepository.saveAndFlush(category);
        return CategoryResponse.of(saved);
    }

    private String toSlug(String name) {
        return name.trim().toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]+", "-").replaceAll("^-|-$", "");
    }
}
