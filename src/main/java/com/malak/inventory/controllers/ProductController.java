package com.malak.inventory.controllers;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.malak.inventory.domain.Product;
import com.malak.inventory.dtos.ApiPageResponse;
import com.malak.inventory.dtos.ApiResponse;
import com.malak.inventory.dtos.ProductDto;
import com.malak.inventory.dtos.QuantityUpdateRequest;
import com.malak.inventory.services.ProductService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;

@SecurityRequirement(name = "BearerAuth")
@RestController
@RequestMapping(path = "/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
	private final ProductService productService;
	
	@GetMapping
	public ResponseEntity<ApiResponse<List<Product>>> getProducts() {
		List<Product> products = productService.getProducts();
		ApiResponse<List<Product>> response = ApiResponse.success(products);
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<Product>> getProduct(@PathVariable long id) {
		Product product = productService.getProdcut(id);
		ApiResponse<Product> response = ApiResponse.success(product);
		return ResponseEntity.ok(response);
	}
	
	@PostMapping
	public ResponseEntity<ApiResponse<Product>> createProduct(@RequestBody ProductDto productDto) {
		Product product = productService.createProduct(productDto);
		ApiResponse<Product> response = ApiResponse.success(product, "product created successfully");
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
				
	}
	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<Product>> updateProduct(@PathVariable long id, @RequestBody ProductDto productDto) {
		Product product = productService.updateProduct(id, productDto);
		ApiResponse<Product> response = ApiResponse.success(product, "product updated successfully");
		return ResponseEntity.ok(response);
	}
	
	@DeleteMapping ResponseEntity<ApiResponse<Object>> deleteProduct(long id) {
		productService.deleteProduct(id);
		ApiResponse<Object> response = ApiResponse.success(null, "Product deleted successfully");
		return ResponseEntity.ok(response);
	}
	
	@PatchMapping("/{id}")
	@Operation(
			summary = "Update product quantity",
			description = "Update the quantity of a product by its ID"
			)
	public ResponseEntity<ApiResponse<Product>> updateProductQuantity(@PathVariable long id, @RequestBody QuantityUpdateRequest request) {
		Product product = productService.udpateProductQuantity(id, request.getQuantity());
		ApiResponse<Product> response = ApiResponse.success(product, "product updated successfully");
		return ResponseEntity.ok(response);
				}
	
	@GetMapping("/products/search")
	@Operation(
			summary = "search for products by keyword",
			description = "search for products by keyword returned in pages")
	public ResponseEntity<ApiPageResponse<Product>> search(
			@RequestParam String keyword,
			@RequestParam(required = false) Integer page,
			@RequestParam(required = false) Integer size
			){
		Page<Product> productPage = productService.searchProducts(keyword, page, size);
		ApiPageResponse<Product> response = ApiPageResponse.success(productPage, "Products retrieved successfully");
		return ResponseEntity.ok(response);
		
	}
	
}
