package com.freshcart.product;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, UUID> {
    boolean existsByTitleIgnoreCase(String title);

    List<Product> findByCategoryId(UUID categoryId);

}
