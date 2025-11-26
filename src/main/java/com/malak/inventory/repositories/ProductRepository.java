package com.malak.inventory.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.malak.inventory.domain.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{

}
