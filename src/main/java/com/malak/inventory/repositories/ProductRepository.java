package com.malak.inventory.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.malak.inventory.domain.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{
	Page<Product> findByNameContainingIgnoreCase(String name, Pageable pageable);
}
