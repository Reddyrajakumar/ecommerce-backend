package com.vishal.service;

import java.util.List;

import com.vishal.exception.ProductException;
import com.vishal.model.Review;
import com.vishal.model.User;
import com.vishal.request.ReviewRequest;

public interface ReviewService {

	public Review createReview(ReviewRequest req, User user) throws ProductException;
	
	public List<Review> getAllReview(Long productId);
}
