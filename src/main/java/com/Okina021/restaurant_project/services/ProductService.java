package com.Okina021.restaurant_project.services;

import com.Okina021.restaurant_project.model.entities.Category;
import com.Okina021.restaurant_project.model.entities.Image;
import com.Okina021.restaurant_project.model.entities.Product;
import com.Okina021.restaurant_project.repositories.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> findAllProducts(){
        return repository.findAll();
    }

    public Product saveProduct(Product product){
        List<Image> images = product.getImages();

        if (images != null && !images.isEmpty()) {

            images.sort(Comparator.comparingInt(img -> img.getPosition() != null ? img.getPosition() : Integer.MAX_VALUE));

            for (int i = 0; i < images.size(); i++) {
                Image img = images.get(i);
                if (img.getPosition() == null) {
                    img.setPosition(i);
                }
            }
        }

        return repository.save(product);
    }

    public Product findById(UUID uuid){
        return repository.findById(uuid).orElseThrow(() -> new EntityNotFoundException("Product not found"));
    }

    public List<Product> findByCategory(Category category){
        return repository.findByCategory(category);
    }

    public Product findByInternalCode(String internalCode) {
        return repository.findByInternalCode(internalCode).orElseThrow(() -> new EntityNotFoundException("Product not found"));
    }

    public void delete(UUID uuid){
        Product product = repository.findById(uuid).orElseThrow(()-> new EntityNotFoundException("Product not found"));
        repository.delete(product);
    }
}
