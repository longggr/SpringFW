package com.example.demo.service;

import com.example.demo.entity.ProductOfferings;

import java.util.List;
import java.util.Optional;

public interface ProductOfferingService {
    List<ProductOfferings> findAll();
    Optional<ProductOfferings> findById(Long id);
    ProductOfferings create(ProductOfferings productOffering);
    Optional<ProductOfferings> update(Long id, ProductOfferings productOffering);
    boolean deleteById(Long id);
}
