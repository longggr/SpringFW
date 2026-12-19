package com.example.demo.repository;


import com.example.demo.entity.ProductOfferings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductOfferingsRepository extends JpaRepository<ProductOfferings, Long> {

}
