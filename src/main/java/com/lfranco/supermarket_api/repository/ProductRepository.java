package com.lfranco.supermarket_api.repository;

import com.lfranco.supermarket_api.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategory(String category);

    boolean existsByBarcode(String barcode);
}