package com.vishal.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.vishal.exception.ProductException;
import com.vishal.model.Product;
import com.vishal.request.CreateProductRequesr;

public interface ProductService {

	public Product createProduct(CreateProductRequesr req);
	
	public String deleteProduct(Long productId) throws ProductException;
	
	public Product updateProduct(Long productId, Product req) throws ProductException;
	
	public Product findProductById(Long id) throws ProductException;
	
	public List<Product> findProductByCategory(String category) throws ProductException;
	
	public Page<Product> getAllProduct(String category, List<String> colors, List<String> sizes, Integer minPrice, 
			Integer maxPrice, Integer minDiscount, String sort, String stock, Integer pageNumber, Integer pageSize) throws ProductException;
	
	public List<Product> findAllProducts();
	
}
