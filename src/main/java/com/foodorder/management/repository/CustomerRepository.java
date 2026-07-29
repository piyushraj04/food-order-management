package com.foodorder.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.foodorder.management.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer>{

	
	boolean existsByEmail(String email);
	boolean existsByContact(Long contact);
	Customer findByContact(Long contact);
	
//	“Does there exist any customer with this contact whose ID is NOT this ID?”
	boolean existsByContactAndCustomerIdNot(Long contact,Integer id);
}
