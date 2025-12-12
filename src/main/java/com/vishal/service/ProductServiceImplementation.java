package com.vishal.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.vishal.exception.ProductException;
import com.vishal.model.Category;
import com.vishal.model.Product;
import com.vishal.repository.CategoryRepository;
import com.vishal.repository.ProductRepository;
import com.vishal.request.CreateProductRequesr;

@Service
public class ProductServiceImplementation implements ProductService {

	@Autowired
	private ProductRepository productRepository;

	@Autowired
	public UserService userService;

	@Autowired
	public CategoryRepository categoryRepository;

	@Override
	public Product createProduct(CreateProductRequesr req) {

		Category topLevel = categoryRepository.findByName(req.getTopLevelCategory());

		if (topLevel == null) {
			Category topLevelCategory = new Category();
			topLevelCategory.setName(req.getTopLevelCategory());
			topLevelCategory.setLevel(1);

			topLevel = categoryRepository.save(topLevelCategory);
		}

		Category secondLevel = categoryRepository.findByNameAndParent(req.getSecondLevelCategory(), req.getTopLevelCategory());

		if (secondLevel == null) {
			Category secondLevelCategory = new Category();
			secondLevel.setName(req.getSecondLevelCategory());
			secondLevel.setParentCategory(topLevel);
			secondLevel.setLevel(2);

			secondLevel = categoryRepository.save(secondLevelCategory);
		}

		Category thirdLevel = categoryRepository.findByNameAndParent(req.getSecondLevelCategory(), req.getTopLevelCategory());
		
		if (thirdLevel == null) {
			Category thirdLevelCategory = new Category();
			thirdLevelCategory.setName(req.getThirdLevelCategory());
			thirdLevelCategory.setParentCategory(secondLevel);
			thirdLevelCategory.setLevel(3);

			topLevel = categoryRepository.save(thirdLevelCategory);
		}

		Product product=new Product();
		product.setTitle(req.getTitle());
		product.setColor(req.getColor());
		product.setDescription(req.getDescription());
		product.setDiscountedPrice(req.getDiscountedPrice());
		product.setDiscountPersent(req.getDiscountPersent());
		product.setImageUrl(req.getImageUrl());
		product.setBrand(req.getBrand());
		product.setPrice(req.getPrice());
		product.setSizes(req.getSize());
		product.setQuatity(req.getQuantity());
		product.setCategory(thirdLevel);
		product.setCreatedAt(LocalDateTime.now());
		
		Product savedProduct=productRepository.save(product);
		
		return savedProduct;
	}

	@Override
	public String deleteProduct(Long productId) throws ProductException {
		
		Product product=findProductById(productId);
		product.getSizes().clear();
		productRepository.delete(product);
		
		return "Product Deleted Successfully";
	}

	@Override
	public Product updateProduct(Long productId, Product req) throws ProductException {
		
		Product product=findProductById(productId);
		
		if(req.getQuatity()!=0)
		{
			product.setQuatity(req.getQuatity());
		}
		
		return productRepository.save(product);
	}

	@Override
	public Product findProductById(Long id) throws ProductException {
		
		Optional<Product> opt = productRepository.findById(id);
	    if (opt.isPresent()) {
	        return opt.get();
	    }
	    throw new ProductException("Product not found with id: " + id);

	}

	@Override
	public List<Product> findProductByCategory(String category) throws ProductException {
		
		return null;
	}

	@Override
	public Page<Product> getAllProduct(String category, List<String> colors, List<String> sizes, Integer minPrice,
			Integer maxPrice, Integer minDiscount, String sort, String stock, Integer pageNumber, Integer pageSize)
			throws ProductException {
		
		
		Pageable pageble=PageRequest.of(pageNumber, pageSize);
		
		List<Product> products=productRepository.filterProducts(category, minPrice, maxPrice, minDiscount, sort);
		
       //---------its check the valid color product is available or not
		//-------first it will check user input for chosen color and it its available then it will set the color
		
		if(!colors.isEmpty())
		{
			products=products.stream().filter(p-> colors.stream().anyMatch(c-> c.equalsIgnoreCase(p.getColor())))
					.collect(Collectors.toList());
		}
		
		//---------it will check the product is available or not
		
		if(stock!=null)
		{
			if(stock.equals("in_stock")){
				products=products.stream().filter(p-> p.getQuatity()>0).collect(Collectors.toList());
			}
			else if(stock.equals("out_of_stock"))
			{
				products=products.stream().filter(p-> p.getQuatity()<1).collect(Collectors.toList());
			}
		}
		
		//-----Pagination------
		
		int startIndex=(int) pageble.getOffset();
		int endIndex=Math.min(startIndex + pageble.getPageSize(), products.size());
		
		List<Product> pageContent=products.subList(startIndex, endIndex);
		
		Page<Product> filteredProducts=new PageImpl<>(pageContent, pageble, products.size());
		
		return filteredProducts;
		
	}

	@Override
	public List<Product> findAllProducts() {
		// TODO Auto-generated method stub
		return productRepository.findAll();
	}

}
