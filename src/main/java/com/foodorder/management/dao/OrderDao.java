package com.foodorder.management.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.foodorder.management.entity.Order;
import com.foodorder.management.repository.MenuItemRepository;
import com.foodorder.management.repository.OrderRepository;

@Repository
public class OrderDao {
	
	@Autowired
	private OrderRepository orderRepository;
	
	@Autowired
	private MenuItemRepository menuItemRepository;
	
	public Order placeOrder(Order order) {
		return orderRepository.save(order);
	}
	
	
	

}
