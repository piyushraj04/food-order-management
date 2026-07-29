package com.foodorder.management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.foodorder.management.entity.MenuItem;

public interface MenuItemRepository extends JpaRepository<MenuItem, Integer> {
	
	//getItemsGreaterThanAValue
	public List<MenuItem> findByPriceGreaterThan(Double price);
	
	public List<MenuItem> findByPrice(Double price);
	
	public List<MenuItem> findByItemName(String name);

	public List<MenuItem> findByItemNameContainingIgnoreCase(String itemName);
}
