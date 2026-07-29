package com.foodorder.management.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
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
import com.foodorder.management.entity.Restaurant;
import com.foodorder.management.service.RestaurantService;

@RestController
@RequestMapping("/restaurants")
public class RestaurantController {
	
	@Autowired
	private RestaurantService restaurantService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Restaurant>> addRestaurant(@RequestBody Restaurant restaurant){
		return restaurantService.addRestaurant(restaurant);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Restaurant>>> getAllRestaurants(){
		return restaurantService.getAllRestaurants();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Optional<Restaurant>>> getRestaurantById( @PathVariable Integer id){
		return restaurantService.getRestaurantById(id);
	}
	
	@PutMapping
	public ResponseEntity<ResponseStructure<Optional<Restaurant>>> updateRestaurant (@RequestBody Restaurant restaurant){
		return restaurantService.updateRestaurant(restaurant);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<Restaurant>> deleteRestaurant(@PathVariable Integer id){
		return restaurantService.deleteRestaurant(id);
	}
	
	@GetMapping("/location/{location}")
	public ResponseEntity<ResponseStructure<List<Restaurant>>> getRestaurantByLocation(@PathVariable String location){
		return restaurantService.getRestaurantByLocation(location);
	}
	
	@GetMapping("/name/{restaurantName}")
	public ResponseEntity<ResponseStructure<List<Restaurant>>> getRestaurantByRestaurantName(@PathVariable String restaurantName){
		return restaurantService.getRestaurantByRestaurantName(restaurantName);
	}
	@PostMapping("/all")
	public String saveAllRestaurents(@RequestBody List<Restaurant> restaurants) {
		return restaurantService.saveAllRestaurents(restaurants);
	}
	
	@GetMapping("/{pageNumber}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<Page<Restaurant>>> getRestaurantByPaginationAndSorting(@PathVariable int pageNumber, @PathVariable int pageSize,@PathVariable String field){
		return restaurantService.getRestaurantByPaginationAndSorting(pageNumber, pageSize, field);
	}
		
	
	
	
	
	

}
