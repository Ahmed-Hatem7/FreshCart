package com.freshcart.category;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

//@Repository
public interface CategoryRepository extends JpaRepository<Category, UUID> {

    boolean existsByNameIgnoreCase(String name);


}
