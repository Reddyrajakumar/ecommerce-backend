package com.vishal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.vishal.model.Rating;

public interface RatingRepository extends JpaRepository<Rating, Long>{

	@Query("SELECT r From Rating r Where r.product.id=:productId")
	List<Rating> getAllProductsRating(Long productId);

}
