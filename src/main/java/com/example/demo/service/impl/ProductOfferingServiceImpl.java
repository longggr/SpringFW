package com.example.demo.service.impl;

import com.example.demo.entity.ProductOfferings;
import com.example.demo.repository.ProductOfferingsRepository;
import com.example.demo.service.ProductOfferingService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductOfferingServiceImpl implements ProductOfferingService {
    private final ProductOfferingsRepository repository;

    public ProductOfferingServiceImpl(ProductOfferingsRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<ProductOfferings> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<ProductOfferings> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public ProductOfferings create(ProductOfferings productOffering) {
        productOffering.setId(null);
        return repository.save(productOffering);
    }

    @Override
    public Optional<ProductOfferings> update(Long id, ProductOfferings productOffering) {
        return repository.findById(id).map(existing -> {
            existing.setName(productOffering.getName());
            existing.setColor(productOffering.getColor());
            return repository.save(existing);
        });
    }

    @Override
    public boolean deleteById(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }
}
