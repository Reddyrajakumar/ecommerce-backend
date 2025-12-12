package com.vishal.service;

import com.vishal.exception.ProductException;
import com.vishal.model.Cart;
import com.vishal.model.User;
import com.vishal.request.AddItemRequest;

public interface CartService {

	public Cart createCart(User user);

	public String addCartItem(Long userId, AddItemRequest req) throws ProductException;

	public Cart findUsercart(Long userId);
}
