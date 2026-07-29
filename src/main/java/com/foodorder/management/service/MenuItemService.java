package com.foodorder.management.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.foodorder.management.dao.MenuItemDao;
import com.foodorder.management.dao.RestaurantDao;
import com.foodorder.management.dto.ResponseStructure;
import com.foodorder.management.entity.MenuItem;
import com.foodorder.management.entity.Restaurant;
import com.foodorder.management.exception.IdNotFoundException;
import com.foodorder.management.exception.PriceException;

@Service
public class MenuItemService {

	@Autowired
	private MenuItemDao menuItemDao;

	@Autowired
	private RestaurantDao restaurantDao;

	public ResponseEntity<ResponseStructure<MenuItem>> addMenuItems(MenuItem menuItem) {
		ResponseStructure<MenuItem> response = new ResponseStructure<MenuItem>();

		// if price is negative
		if (menuItem.getPrice() < 0) {
			throw new PriceException("Price must be positive");
		}

		// if restaurent is not there
		if (menuItem.getRestaurant().getRestaurantId() == null) {
			throw new IdNotFoundException("Id must be passed to add any menu item...");
		}

//		Optional<Restaurant> restaurant = restaurantDao.getRestaurantById(menuItem.getRestaurant().getRestaurantId());

		Optional<Restaurant> opt = restaurantDao.getRestaurantById(menuItem.getRestaurant().getRestaurantId());
		menuItem.setRestaurant(opt.get());

		if (opt.isPresent()) {
			MenuItem item = menuItemDao.addMenuItems(menuItem);
			response.setData(item);
			response.setMessage("Menu item is added successfully in the restaurant " + opt.get().getRestaurantName()
					+ " with id " + opt.get().getRestaurantId());
			response.setStatusCode(HttpStatus.OK.value());
			return new ResponseEntity<ResponseStructure<MenuItem>>(response, HttpStatus.OK);
		} else {
			throw new IdNotFoundException("No Restaurent found with id " + opt.get().getRestaurantId());
		}

	}

	// getMenuitembyid
	public ResponseEntity<ResponseStructure<Optional<MenuItem>>> getMenuItemById(Integer id) {
		ResponseStructure<Optional<MenuItem>> response = new ResponseStructure<Optional<MenuItem>>();
		Optional<MenuItem> opt = menuItemDao.getMenuItemById(id);
		if (opt.isEmpty()) {
			throw new IdNotFoundException("No records found with this id " + id);
		} else {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Fetched ");
			response.setData(menuItemDao.getMenuItemById(id));
			return new ResponseEntity<ResponseStructure<Optional<MenuItem>>>(response, HttpStatus.OK);
		}

	}

	public ResponseEntity<ResponseStructure<List<MenuItem>>> getAllMenuitems() {

		ResponseStructure<List<MenuItem>> response = new ResponseStructure<List<MenuItem>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Fetch all menuitems...");
		response.setData(menuItemDao.getAllMenuitems());

		return new ResponseEntity<ResponseStructure<List<MenuItem>>>(response, HttpStatus.OK);
	}

	public ResponseEntity<ResponseStructure<MenuItem>> updateMenuItem(MenuItem menuItem) {
		if(menuItem.getItemId()==null) {
			throw new IdNotFoundException("Id must be there");
		}
		ResponseStructure<MenuItem> response = new ResponseStructure<MenuItem>();
		Optional<MenuItem> opt = menuItemDao.getMenuItemById(menuItem.getItemId());
		
		if(opt.isEmpty()) {
			throw new IdNotFoundException("No item present for this id ");
		}
		else {
		    MenuItem item = menuItemDao.updateMenuItem(menuItem);
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Item updated");
			response.setData(item);
			return new ResponseEntity<ResponseStructure<MenuItem>>(response,HttpStatus.OK);
		}
		
	}
	
	public ResponseEntity<ResponseStructure<MenuItem>> updatePrice(Integer id, Double price){
		Optional<MenuItem> opt = menuItemDao.getMenuItemById(id);
		ResponseStructure<MenuItem> response = new ResponseStructure<MenuItem>();
		MenuItem existingItem = opt.get();
		if(opt.isPresent()) {
			existingItem.setPrice(price);
			MenuItem updatedItem =  menuItemDao.updateMenuItem(existingItem);
			
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Price updated");
			response.setData(updatedItem);
			
			return new ResponseEntity<ResponseStructure<MenuItem>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("No item found with this id "+id);
		}
	}
	
	public ResponseEntity<ResponseStructure<MenuItem>> deleteMenuItemById(Integer id){
		Optional<MenuItem> opt = menuItemDao.getMenuItemById(id);
		MenuItem deleteItem = opt.get();
		ResponseStructure<MenuItem> response = new ResponseStructure<MenuItem>();
		if(opt.isPresent()) {
			menuItemDao.deleteMenuItemById(id);
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Deleted Menu item with id "+id);
			response.setData(deleteItem);
			
			return new ResponseEntity<ResponseStructure<MenuItem>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("No menu item found with id "+id);
		}
	}
	
	public ResponseEntity<ResponseStructure<List<MenuItem>>> findByPriceGreaterThan(Double price){
		List<MenuItem> items = menuItemDao.findByPriceGreaterThan(price);
		ResponseStructure<List<MenuItem>> response = new ResponseStructure<List<MenuItem>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Fetched all items with with greater than "+price);
		response.setData(items);
		
		return new ResponseEntity<ResponseStructure<List<MenuItem>>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<MenuItem>>> findByItemName(String name){
//		List<MenuItem> items = menuItemDao.findByItemName(name);
		List<MenuItem> items = menuItemDao.findByItemNameContainingIgnoreCase(name);
		ResponseStructure<List<MenuItem>> response = new ResponseStructure<List<MenuItem>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Fetched items with name "+name);
		response.setData(items);
		return new ResponseEntity<ResponseStructure<List<MenuItem>>>(response,HttpStatus.OK);
	}
}
