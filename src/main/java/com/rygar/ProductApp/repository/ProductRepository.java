package com.rygar.ProductApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rygar.ProductApp.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

}
