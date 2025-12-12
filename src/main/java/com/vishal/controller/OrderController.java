package com.vishal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vishal.exception.OrderException;
import com.vishal.exception.UserException;
import com.vishal.model.Address;
import com.vishal.model.OrderT;
import com.vishal.model.User;
import com.vishal.service.OrderService;
import com.vishal.service.UserService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

	@Autowired
	private OrderService orderService;
	
	@Autowired
	private UserService userService;
	
	@PostMapping("/")
	public ResponseEntity<OrderT> createOrder(@RequestBody Address shippAddress,
			@RequestHeader("Authorization") String jwt) throws UserException, OrderException{
		
		User user=userService.findUserProfileByJwt(jwt);
		OrderT order=orderService.createOrder(user, shippAddress);
		
		return new ResponseEntity<OrderT>(order, HttpStatus.CREATED);
	}
	
	
	@GetMapping("/user")
	public ResponseEntity<List<OrderT>> userOrderHistory(@RequestHeader("Authorization") String jwt) throws UserException, OrderException{
		
		User user=userService.findUserProfileByJwt(jwt);
		List<OrderT> orders=orderService.userOrderHistory(user.getId());
		
		return new ResponseEntity<>(orders, HttpStatus.CREATED);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<OrderT> findOrderById(@PathVariable("id") Long orderId,
			@RequestHeader("Authorization") String jwt) throws UserException, OrderException{
		
		User user=userService.findUserProfileByJwt(jwt);
		OrderT order=orderService.findOrderById(orderId);
		
		
		return new ResponseEntity<>(order, HttpStatus.CREATED);
	}
}
