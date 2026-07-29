package com.foodorder.management.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CustomerRequestDTO {
	
	
	@NotBlank
	private String customerName;
	
	@NotNull
	@Email
	@Column(unique = true,nullable=false)
	private String email;
	
	@NotNull
	@Column(unique = true,nullable=false)
//	@Pattern(regexp = "^[0-9]{10}$") --> Give it in Service layer
	private Long contact;
	
	private String address;


	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Long getContact() {
		return contact;
	}

	public void setContact(Long contact) {
		this.contact = contact;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}
	
	
	

}
