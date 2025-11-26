package com.malak.inventory.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.malak.inventory.domain.Product;
import com.malak.inventory.dtos.ProductDto;
import com.malak.inventory.repositories.ProductRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {
	private final ProductRepository productRepository;
	
	public List<Product> getAllProducts(){
		return productRepository.findAll();
	}
	
	public Product getProdcut(long id) {
		return productRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("no product with this id"));
	}
	
	public Product createProduct(ProductDto productDto) {
		new Product();
		Product product = Product
				.builder()
				.name(productDto.getName())
				.quantity(productDto.getQuantity())
				.price(productDto.getPrice())
				.build();
		return productRepository.save(product);
	}

	public void deleteProduct(long id) {
		Product product = productRepository.findById(id).orElseThrow(() -> new EntityNotFoundException());
		productRepository.delete(product);
	}

	public Product updateProduct(long id, ProductDto productDto) {
		Product product = productRepository.findById(id).orElseThrow(() -> new EntityNotFoundException());
		product.setName(productDto.getName());
		product.setPrice(productDto.getPrice());
		product.setQuantity(productDto.getQuantity());
		return productRepository.save(product);
	}

	public Product udpateProductQuantity(long id, long quantity) {
		Product product = productRepository.findById(id).orElseThrow(() -> new EntityNotFoundException());
		product.setQuantity(quantity);
		return productRepository.save(product);
	}
}
