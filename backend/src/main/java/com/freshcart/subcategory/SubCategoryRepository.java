package com.freshcart.subcategory;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface SubCategoryRepository extends JpaRepository<SubCategory, UUID> {
    boolean existsByNameIgnoreCase(String name);

    List<SubCategory> findByCategoryId(UUID id);

}
