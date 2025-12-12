package com.vishal.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vishal.exception.ProductException;
import com.vishal.model.Product;
import com.vishal.model.Rating;
import com.vishal.model.User;
import com.vishal.repository.RatingRepository;
import com.vishal.request.RatingRequest;

@Service
public class RatingServiceImplementation implements RatingService {
	
	@Autowired
	private RatingRepository ratingRepository;
	
	@Autowired
	private ProductService productService;

	@Override
	public Rating createRating(RatingRequest req, User user) throws ProductException {
		
		Product product=productService.findProductById(req.getProductId());
		
		Rating rating=new Rating();
		rating.setProduct(product);
		rating.setUser(user);
		rating.setRating(req.getRating());
		rating.setCreatedAt(LocalDateTime.now());
		
		return ratingRepository.save(rating);
	}

	@Override
	public List<Rating> getProductrating(Long productId) {
		
		return ratingRepository.getAllProductsRating(productId);
	}

}
