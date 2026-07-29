package com.foodorder.management.controller;

import java.util.List;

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

import com.foodorder.management.dto.CustomerRequestDTO;
import com.foodorder.management.dto.CustomerResponseDTO;
import com.foodorder.management.dto.CustomerUpdateDTO;
import com.foodorder.management.dto.ResponseStructure;
import com.foodorder.management.service.CustomerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/customers")
public class CustomerController {

	@Autowired
	private CustomerService customerService;

	// create customer
	@PostMapping
	public ResponseEntity<ResponseStructure<CustomerResponseDTO>> createCustomer(
			@Valid @RequestBody CustomerRequestDTO dto) {
		return customerService.createCustomer(dto);
	}

	// get all customers

	@GetMapping
	public ResponseEntity<ResponseStructure<List<CustomerResponseDTO>>> getAllCustomers() {
		return customerService.getAllCustomers();
	}

	// getCustomerById
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<CustomerResponseDTO>> getCustomerById(@PathVariable Integer id) {
		return customerService.getCustomerById(id);
	}

	// updateCustomer
	@PutMapping()
	public ResponseEntity<ResponseStructure<CustomerResponseDTO>> updateCustomer(@RequestBody CustomerUpdateDTO updateDTO) {
		return customerService.updateCustomer(updateDTO);
	}

	// deleteCustomer
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<CustomerResponseDTO>> deleteCustomer(@PathVariable Integer id) {
		return customerService.deleteCustomer(id);
	}

	@GetMapping("/contact/{contact}")
	public ResponseEntity<ResponseStructure<CustomerResponseDTO>> getCustomerByContact(@PathVariable Long contact) {
		return customerService.getCustomerByContact(contact);
	}

}
