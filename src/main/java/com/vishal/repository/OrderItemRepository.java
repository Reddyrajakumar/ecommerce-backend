package com.vishal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vishal.model.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long>{

}
