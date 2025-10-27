package com.Okina021.restaurant_project.controllers;

import com.Okina021.restaurant_project.model.entities.Category;
import com.Okina021.restaurant_project.model.entities.Product;
import com.Okina021.restaurant_project.services.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Product>> listProducts() {
        return ResponseEntity.ok(service.findAllProducts());
    }

    @GetMapping("/id/{uuid}")
    public ResponseEntity<Product> getProduct(@PathVariable UUID uuid) {
        return ResponseEntity.ok(service.findById(uuid));
    }

    @GetMapping("/internal_code/{internalCode}")
    public ResponseEntity<Product> getProduct(@PathVariable String internalCode) {
        return ResponseEntity.ok(service.findByInternalCode(internalCode));
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product>> listProductByCategory(@PathVariable Category category) {
        return ResponseEntity.ok(service.findByCategory(category));
    }

    @PostMapping
    public ResponseEntity<Product> saveProduct(@RequestBody Product product) {
        return ResponseEntity.ok(service.saveProduct(product));
    }

    @DeleteMapping("/delete/{uuid}")
    public ResponseEntity<Void> deleteProduct(@PathVariable UUID uuid) {
        service.delete(uuid);
        return ResponseEntity.noContent().build();
    }
}
