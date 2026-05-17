package com.example.product_search.productsearch.service;

import com.example.product_search.productsearch.model.Product;
import com.example.product_search.productsearch.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Product save(Product product) {
        return productRepository.save(product);
    }

    public List<Product> searchByName(String name) {
        return productRepository.findByName(name);
    }

    public List<Product> searchByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    public List<Product> searchByPriceRange(Double minPrice, Double maxPrice) {
        return productRepository.findByPriceBetween(minPrice, maxPrice);
    }

    public List<Product> searchByNameAndCategory(String name, String category) {
        return productRepository.findByNameAndCategory(name, category);
    }

    public Iterable<Product> getAll() {
        return productRepository.findAll();
    }
}
