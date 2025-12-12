package com.vishal.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vishal.exception.OrderException;
import com.vishal.model.Address;
import com.vishal.model.Cart;
import com.vishal.model.CartItem;
import com.vishal.model.OrderItem;
import com.vishal.model.OrderT;
import com.vishal.model.User;
import com.vishal.repository.AddressRepository;
import com.vishal.repository.CartRepository;
import com.vishal.repository.OrderItemRepository;
import com.vishal.repository.OrderRepository;
import com.vishal.repository.UserRepository;

@Service
public class OrderServiceImplementation implements OrderService {
	
	@Autowired
	private OrderRepository orderRepository;
	
	@Autowired
	private CartService cartService;
	
	@Autowired
	private AddressRepository addressRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private OrderItemService orderItemService;
	
	@Autowired
	private OrderItemRepository orderItemRepository;
	

	@Override
	public OrderT createOrder(User user, Address shippAddress) throws OrderException {
		
		shippAddress.setUser(user);
		Address address=addressRepository.save(shippAddress);
		user.getAddress().add(address);
		userRepository.save(user);
		
		Cart cart=cartService.findUsercart(user.getId());
		List<OrderItem> orderItems=new ArrayList<>();
		
		for(CartItem item: cart.getCartItem())
		{
			OrderItem orderItem=new OrderItem();
			
			orderItem.setPrice(item.getPrice());
			orderItem.setProduct(item.getProduct());
			orderItem.setQuantity(item.getQuantity());
			orderItem.setSize(item.getSize());
			orderItem.setUserId(item.getUserId());
			orderItem.setDiscountedPrice(item.getDiscountedPrice());
			
			OrderItem creaOrderItem=orderItemRepository.save(orderItem);
			
			orderItems.add(creaOrderItem);
		}
		
		OrderT createdOrder=new OrderT();
		
		createdOrder.setUser(user);
		createdOrder.setOrderItem(orderItems);
		createdOrder.setTotalPrice(cart.getTotalPrice());
		createdOrder.setTotalDiscountedPrice(cart.getTotalDiscountedPrice());
		createdOrder.setDiscounte(cart.getDiscounte());
		createdOrder.setTotalItem(cart.getTotalItem());
		createdOrder.setShippingAddress(address);
		createdOrder.setOrderDate(LocalDateTime.now());
		
		OrderT savedOrder=orderRepository.save(createdOrder);
		
		for(OrderItem item:orderItems)
		{
			item.setOrder(savedOrder);
			orderItemRepository.save(item);
		}
		
		return savedOrder;
	}

	@Override
	public OrderT findOrderById(Long orderId) throws OrderException {
		
		Optional<OrderT> opt=orderRepository.findById(orderId);
		
		if(opt.isPresent())
		{
			return opt.get();
		}
		throw new OrderException("Order not fount using this id - "+orderId);

	}

	@Override
	public List<OrderT> userOrderHistory(Long UserId) throws OrderException {
		
		List<OrderT> orders=orderRepository.getUserOrder(UserId);
		
		return orders;
	}

	@Override
	public OrderT placedOrder(Long orderId) throws OrderException {
		
		OrderT order=findOrderById(orderId);
		order.setOrderStatus("PLACED");
		order.getPaymentDetails().setPaymentId("COMPLETED");
		
		return order;
	}

	@Override
	public OrderT confirmedDate(Long orderId) throws OrderException {
		
		OrderT order=findOrderById(orderId);
		order.setOrderStatus("CONFIRMED");
		
		return orderRepository.save(order);
	}

	@Override
	public OrderT shippedOrder(Long orderId) throws OrderException {
		
		OrderT order=findOrderById(orderId);
		order.setOrderStatus("SHIPPED");
		
		
		return orderRepository.save(order);
	}

	@Override
	public OrderT deliveredOrder(Long orderId) throws OrderException {
		
		OrderT order=findOrderById(orderId);
		order.setOrderStatus("DELIVERED");
		
		return orderRepository.save(order);
	}

	@Override
	public OrderT cancledOrder(Long orderId) throws OrderException {
		OrderT order=findOrderById(orderId);
		order.setOrderStatus("CANCELLED");
		
		return orderRepository.save(order);
	}

	@Override
	public List<OrderT> getAllOrders() {
		
		return orderRepository.findAll();
	}

	@Override
	public void deleteOrder(Long orderId) throws OrderException {
		
		OrderT order=findOrderById(orderId);
		
		orderRepository.deleteById(orderId);
		
	}

}
