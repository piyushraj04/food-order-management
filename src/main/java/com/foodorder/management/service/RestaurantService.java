package com.foodorder.management.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.foodorder.management.dao.RestaurantDao;
import com.foodorder.management.dto.ResponseStructure;
import com.foodorder.management.entity.Restaurant;
import com.foodorder.management.exception.IdNotFoundException;

@Service
public class RestaurantService {

	@Autowired
	private RestaurantDao restaurantDao;

	public ResponseEntity<ResponseStructure<Restaurant>> addRestaurant(Restaurant restaurant) {
		ResponseStructure<Restaurant> response = new ResponseStructure<Restaurant>();

		restaurantDao.addRestaurant(restaurant);
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Restaurant Record saved successfully...");
		response.setData(restaurant);

		return new ResponseEntity<ResponseStructure<Restaurant>>(response, HttpStatus.OK);
	}

	public ResponseEntity<ResponseStructure<List<Restaurant>>> getAllRestaurants() {
		ResponseStructure<List<Restaurant>> response = new ResponseStructure<List<Restaurant>>();

		List<Restaurant> restaurants = restaurantDao.getAllRestaurants();

		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("All Restaurants Fetched");
		response.setData(restaurants);

		return new ResponseEntity<ResponseStructure<List<Restaurant>>>(response, HttpStatus.OK);
	}

	public ResponseEntity<ResponseStructure<Optional<Restaurant>>> getRestaurantById(Integer id) {
		ResponseStructure<Optional<Restaurant>> response = new ResponseStructure<Optional<Restaurant>>();
		Optional<Restaurant> opt = restaurantDao.getRestaurantById(id);

		if (opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Fetched restaurant with id: " + id);
			response.setData(opt);

			return new ResponseEntity<ResponseStructure<Optional<Restaurant>>>(response, HttpStatus.OK);
		} else {
			throw new IdNotFoundException("No Restaurant found with id " + id);
		}
	}

	public ResponseEntity<ResponseStructure<Optional<Restaurant>>> updateRestaurant(Restaurant restaurant) {
		ResponseStructure<Optional<Restaurant>> response = new ResponseStructure<Optional<Restaurant>>();
		Optional<Restaurant> opt = restaurantDao.getRestaurantById(restaurant.getRestaurantId());
		if (opt.get().getRestaurantId() == null) {
			throw new IdNotFoundException("Id must be present to update a record...");
		}
		if (opt.isPresent()) {
			restaurantDao.updateRestaurant(restaurant);
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Record Updated");
			response.setData(opt);

			return new ResponseEntity<ResponseStructure<Optional<Restaurant>>>(response, HttpStatus.OK);
		} else {
			throw new IdNotFoundException("No record found with this id...");
		}
	}

	public ResponseEntity<ResponseStructure<Restaurant>> deleteRestaurant(Integer id) {
		ResponseStructure<Restaurant> response = new ResponseStructure<Restaurant>();
		Optional<Restaurant> opt = restaurantDao.getRestaurantById(id);
		if (opt.isEmpty()) {
			throw new IdNotFoundException("No record found with this id");
		} else {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Deleted restaurant with id " + id);
			response.setData(opt.get());
			restaurantDao.deleteRestaurant(id);
			return new ResponseEntity<ResponseStructure<Restaurant>>(response, HttpStatus.OK);
		}
	}

	public ResponseEntity<ResponseStructure<List<Restaurant>>> getRestaurantByLocation(String location) {
		ResponseStructure<List<Restaurant>> response = new ResponseStructure<List<Restaurant>>();
		List<Restaurant> restaurants = restaurantDao.getRestaurantByLocation(location);
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Fetched all restaurents near " + location);
		response.setData(restaurants);
		return new ResponseEntity<ResponseStructure<List<Restaurant>>>(response, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Restaurant>>> getRestaurantByRestaurantName(String restaurantName) {
		ResponseStructure<List<Restaurant>> response = new ResponseStructure<List<Restaurant>>();
		List<Restaurant> restaurants = restaurantDao.getRestaurantByRestaurantName(restaurantName);
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Fetched restaurents named  " + restaurantName);
		response.setData(restaurants);
		return new ResponseEntity<ResponseStructure<List<Restaurant>>>(response, HttpStatus.OK);
	}
	

	public String saveAllRestaurents(List<Restaurant> restaurants) {
		 restaurantDao.saveAllRestaurents(restaurants);
		 return "saved all restaurants";	
	}
	
	public ResponseEntity<ResponseStructure<Page<Restaurant>>> getRestaurantByPaginationAndSorting(int pageNumber, int pageSize, String field){
		ResponseStructure<Page<Restaurant>> response = new ResponseStructure<Page<Restaurant>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("fetched restaurants by pagination and sorting based in page no : "+pageNumber+" pageSize : "+pageSize+" and sorting based on field : "+field);
		response.setData(restaurantDao.getRestaurantByPaginationAndSorting(pageNumber, pageSize, field));
		return new ResponseEntity<ResponseStructure<Page<Restaurant>>>(response,HttpStatus.OK);
		
	}
	
	

}
