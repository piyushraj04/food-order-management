package com.foodorder.management.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;

public class RestaurentRequestDTO {
	@NotBlank
	@Column(nullable = false)
	private String restaurantName;

	private String location;

	public String getRestaurantName() {
		return restaurantName;
	}

	public void setRestaurantName(String restaurantName) {
		this.restaurantName = restaurantName;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}
	
	

}
