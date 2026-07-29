package com.foodorder.management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.foodorder.management.entity.Restaurant;

public interface RestaurantRepository extends JpaRepository<Restaurant, Integer>{
	
	public List<Restaurant> findByLocation(String location);
	public List<Restaurant> findByRestaurantName(String restaurantName);

}
