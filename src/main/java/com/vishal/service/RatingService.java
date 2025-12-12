package com.vishal.service;

import java.util.List;

import com.vishal.exception.ProductException;
import com.vishal.model.Rating;
import com.vishal.model.User;
import com.vishal.request.RatingRequest;

public interface RatingService {

	public Rating createRating(RatingRequest req, User user) throws ProductException;
	
	public List<Rating> getProductrating(Long productId);
	
	
	
}
