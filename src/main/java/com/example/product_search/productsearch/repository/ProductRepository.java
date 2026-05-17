package com.example.product_search.productsearch.repository;

import com.example.product_search.productsearch.model.Product;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface ProductRepository extends ElasticsearchRepository<Product, String> {

    // isme göre ara
    List<Product> findByName(String name);

    // kategoriye göre ara
    List<Product> findByCategory(String category);

    // fiyat aralığına göre ara
    List<Product> findByPriceBetween(Double minPrice, Double maxPrice);

    // isim ve kategoriye göre ara
    List<Product> findByNameAndCategory(String name, String category);
}
