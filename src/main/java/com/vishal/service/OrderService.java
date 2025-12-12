package com.vishal.service;

import java.util.List;

import com.vishal.exception.OrderException;
import com.vishal.model.Address;
import com.vishal.model.OrderT;
import com.vishal.model.User;

public interface OrderService {

	public OrderT createOrder(User user, Address shippingAddress) throws OrderException;
	
	public OrderT findOrderById(Long orderId) throws OrderException;
	
	public List<OrderT> userOrderHistory(Long UserId) throws OrderException;
	
	public OrderT placedOrder(Long orderId) throws OrderException;
	
	public OrderT confirmedDate(Long orderId) throws OrderException;
	
	public OrderT shippedOrder(Long orderId) throws OrderException;
	
	public OrderT deliveredOrder(Long orderId) throws OrderException;
	
	public OrderT cancledOrder(Long orderId) throws OrderException;
	
	public List<OrderT> getAllOrders();
	
	public void deleteOrder(Long orderId)throws OrderException;
	
}
