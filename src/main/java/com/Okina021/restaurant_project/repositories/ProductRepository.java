package com.Okina021.restaurant_project.repositories;

import com.Okina021.restaurant_project.model.entities.Category;
import com.Okina021.restaurant_project.model.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {
    List<Product> findByCategory(Category category);

    Optional<Product> findByInternalCode(String internalCode);
}
