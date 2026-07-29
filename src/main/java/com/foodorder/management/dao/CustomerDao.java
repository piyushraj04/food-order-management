package com.foodorder.management.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.foodorder.management.entity.Customer;
import com.foodorder.management.repository.CustomerRepository;

@Repository
public class CustomerDao {

	@Autowired
	private CustomerRepository customerRepository;

	// create Customer
	public Customer createCustomer(Customer customer) {
		return customerRepository.save(customer);
	}

//	checkEmailExistence
	public Boolean checkEmailExistence(String email) {
		return customerRepository.existsByEmail(email);
	}

//	checkContactExistence
	public Boolean checkContactExistence(Long contact) {
		return customerRepository.existsByContact(contact);
	}

	// get all customers
	public List<Customer> getAllCustomers() {
		return customerRepository.findAll();
	}

	// getById
	public Optional<Customer> getCustomerById(Integer id) {
		return customerRepository.findById(id);
	}

	// updateCustomer
	public Customer updateCustomer(Customer customer) {
		return customerRepository.save(customer);
	}

	// deleteCustomer
	public void deleteCustomer(Integer id) {
		customerRepository.deleteById(id);
	}

	// getCustomerByContact
	public Customer getCustomerByContact(Long contact) {
		return customerRepository.findByContact(contact);
	}
	
	public Boolean existsByContactAndIdNot(Long contact,Integer id) {
		return customerRepository.existsByContactAndCustomerIdNot(contact, id);
	}

}
