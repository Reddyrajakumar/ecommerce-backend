package com.vishal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.vishal.model.OrderT;

public interface OrderRepository extends JpaRepository<OrderT, Long> {

	
	@Query("SELECT o FROM OrderT o WHERE o.user.id = :userId AND (o.orderStatus = 'PLACED' OR o.orderStatus = 'CONFIRMED' OR o.orderStatus = 'SHIPPED' OR o.orderStatus = 'DELIVERED')")
	public List<OrderT> getUserOrder(@Param("userId") Long userId);
}
