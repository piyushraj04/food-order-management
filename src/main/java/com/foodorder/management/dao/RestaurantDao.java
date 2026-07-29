package com.foodorder.management.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.foodorder.management.entity.Restaurant;
import com.foodorder.management.repository.RestaurantRepository;

@Repository
public class RestaurantDao {
	
	@Autowired
	private RestaurantRepository restaurantRepository;
	
	public Restaurant addRestaurant(Restaurant restaurant) {
		return restaurantRepository.save(restaurant);
	}
	public List<Restaurant> getAllRestaurants(){
		return restaurantRepository.findAll();
	}
	public Optional<Restaurant> getRestaurantById(Integer id) {
		return restaurantRepository.findById(id);
	}
	
	public Restaurant updateRestaurant(Restaurant restaurant){
		return restaurantRepository.save(restaurant);
	}
	
	public void deleteRestaurant(Integer id) {
		 restaurantRepository.deleteById(id);
	}
	
	public List<Restaurant> saveAllRestaurents(List<Restaurant> restaurants){
		return restaurantRepository.saveAll(restaurants);
	}
	
	public List<Restaurant> getRestaurantByLocation(String location) {
		return restaurantRepository.findByLocation(location);
	}
	public List<Restaurant> getRestaurantByRestaurantName(String restaurantName) {
		return restaurantRepository.findByRestaurantName(restaurantName);
	}
	public Page<Restaurant> getRestaurantByPaginationAndSorting(int pageNumber, int pageSize, String field){
		return restaurantRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field).descending()));
	}
	
	
	

}
