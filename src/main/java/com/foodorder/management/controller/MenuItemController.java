package com.foodorder.management.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.foodorder.management.dto.ResponseStructure;
import com.foodorder.management.entity.MenuItem;
import com.foodorder.management.service.MenuItemService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/menuitems")
public class MenuItemController {

	@Autowired
	private MenuItemService menuItemService;

	@PostMapping
	public ResponseEntity<ResponseStructure<MenuItem>> addMenuItems( @Valid @RequestBody MenuItem menuItem) {
		return menuItemService.addMenuItems(menuItem);
	}
	@GetMapping
	public ResponseEntity<ResponseStructure<List<MenuItem>>> getAllMenuitems(){
		return menuItemService.getAllMenuitems();
	}
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Optional<MenuItem>>> getMenuItems(@PathVariable Integer id) {
		return menuItemService.getMenuItemById(id);
	}
	@PutMapping
	public ResponseEntity<ResponseStructure<MenuItem>> updateMenuItem(@RequestBody MenuItem menuItem) {
		return menuItemService.updateMenuItem(menuItem);
	}

	@PutMapping("/{id}/{price}")
	public ResponseEntity<ResponseStructure<MenuItem>> updatePrice(@PathVariable Integer id, @PathVariable Double price){
		return menuItemService.updatePrice(id, price);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<MenuItem>> deleteMenuItemById(@PathVariable Integer id){
		return  menuItemService.deleteMenuItemById(id);
	}
	
	@GetMapping("/price/{price}")
	public ResponseEntity<ResponseStructure<List<MenuItem>>> findByPriceGreaterThan(@PathVariable Double price){
		return menuItemService.findByPriceGreaterThan(price);
	}
	
	@GetMapping("/name/{name}")
	public ResponseEntity<ResponseStructure<List<MenuItem>>> findByItemName(@PathVariable String name){
		return menuItemService.findByItemName(name);
	}
}
