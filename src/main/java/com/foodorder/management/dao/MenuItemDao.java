package com.foodorder.management.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.foodorder.management.entity.MenuItem;
import com.foodorder.management.repository.MenuItemRepository;

@Repository
public class MenuItemDao {
	
	@Autowired
	private MenuItemRepository menuItemRepository;
	
	public MenuItem addMenuItems(MenuItem menuItem) {
		return menuItemRepository.save(menuItem);
	}
	
	public Optional<MenuItem> getMenuItemById(Integer id) {
		return menuItemRepository.findById(id);
	}
	public List<MenuItem> getAllMenuitems(){
		return menuItemRepository.findAll();
	}
	public MenuItem updateMenuItem(MenuItem menuItem) {
		return menuItemRepository.save(menuItem);
	}
	public void deleteMenuItemById(Integer id) {
		menuItemRepository.deleteById(id);
	}
	public List<MenuItem> findByPriceGreaterThan(Double price){
		return menuItemRepository.findByPriceGreaterThan(price);
	}
	
	public List<MenuItem> findByPrice(Double price){
		return menuItemRepository.findByPrice(price);
	}
	
	public List<MenuItem> findByItemName(String name){
		return menuItemRepository.findByItemName(name);
	}
	
	public List<MenuItem> findByItemNameContainingIgnoreCase(String itemName){
		return menuItemRepository.findByItemNameContainingIgnoreCase(itemName);
	}
	
	
}
