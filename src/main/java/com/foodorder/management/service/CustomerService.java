package com.foodorder.management.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.foodorder.management.dao.CustomerDao;
import com.foodorder.management.dto.CustomerRequestDTO;
import com.foodorder.management.dto.CustomerResponseDTO;
import com.foodorder.management.dto.CustomerUpdateDTO;
import com.foodorder.management.dto.ResponseStructure;
import com.foodorder.management.entity.Customer;
import com.foodorder.management.exception.DuplicateContactException;
import com.foodorder.management.exception.DuplicateEmailException;
import com.foodorder.management.exception.IdNotFoundException;

@Service
public class CustomerService {

	@Autowired
	private CustomerDao customerDao;

	// create Customer
	public ResponseEntity<ResponseStructure<CustomerResponseDTO>> createCustomer(CustomerRequestDTO dto) {

		if (dto.getContact().toString().length() != 10) {
			throw new DataIntegrityViolationException("Mobile Number length should must be exact 10 digits");
		}
		if (customerDao.checkContactExistence(dto.getContact())) {
			throw new DataIntegrityViolationException("Phone No already exists");
		}
		if (customerDao.checkEmailExistence(dto.getEmail())) {
			throw new DuplicateEmailException("This Email is already registered...it must be unique...");
		}

		Customer customer = new Customer();

		customer.setCustomerName(dto.getCustomerName());

		customer.setEmail(dto.getEmail());

		customer.setContact(dto.getContact());

		customer.setAddress(dto.getAddress());

		Customer savedCustomer = customerDao.createCustomer(customer);

		CustomerResponseDTO responseDTO = new CustomerResponseDTO();
		responseDTO.setCustomerId(savedCustomer.getCustomerId());
		responseDTO.setCustomerName(savedCustomer.getCustomerName());
		responseDTO.setEmail(savedCustomer.getEmail());
		responseDTO.setContact(savedCustomer.getContact());
		responseDTO.setAddress(savedCustomer.getAddress());

		ResponseStructure<CustomerResponseDTO> response = new ResponseStructure<CustomerResponseDTO>();

		response.setStatusCode(HttpStatus.CREATED.value());

		response.setMessage("Customer Registered Successfully...😁");

		response.setData(responseDTO);

		return new ResponseEntity<ResponseStructure<CustomerResponseDTO>>(response, HttpStatus.CREATED);

	}

	// get all customers
	public ResponseEntity<ResponseStructure<List<CustomerResponseDTO>>> getAllCustomers() {
		List<CustomerResponseDTO> listDTO = new ArrayList<CustomerResponseDTO>();
		List<Customer> customers = customerDao.getAllCustomers();
		ResponseStructure<List<CustomerResponseDTO>> response = new ResponseStructure<List<CustomerResponseDTO>>();
		for (Customer customer : customers) {
			CustomerResponseDTO dto = new CustomerResponseDTO();
			dto.setCustomerId(customer.getCustomerId());
			dto.setCustomerName(customer.getCustomerName());
			dto.setEmail(customer.getEmail());
			dto.setContact(customer.getContact());
			dto.setAddress(customer.getAddress());
			listDTO.add(dto);
		}

		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Fetched all customer details");
		response.setData(listDTO);

		return new ResponseEntity<ResponseStructure<List<CustomerResponseDTO>>>(response, HttpStatus.OK);
	}

	// getCustomerById
	public ResponseEntity<ResponseStructure<CustomerResponseDTO>> getCustomerById(Integer id) {
		ResponseStructure<CustomerResponseDTO> response = new ResponseStructure<CustomerResponseDTO>();
		Optional<Customer> opt = customerDao.getCustomerById(id);
		if (opt.isPresent()) {

			CustomerResponseDTO responseDTO = new CustomerResponseDTO();
			responseDTO.setCustomerId(opt.get().getCustomerId());
			responseDTO.setCustomerName(opt.get().getCustomerName());
			responseDTO.setEmail(opt.get().getEmail());
			responseDTO.setAddress(opt.get().getAddress());
			responseDTO.setContact(opt.get().getContact());

			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Customer with id " + id + " is exists");
			response.setData(responseDTO);

			return new ResponseEntity<ResponseStructure<CustomerResponseDTO>>(response, HttpStatus.OK);
		} else {
			throw new IdNotFoundException("No record available with id " + id + " in db...");
		}
	}

	// updateCustomer

	public ResponseEntity<ResponseStructure<CustomerResponseDTO>> updateCustomer(CustomerUpdateDTO updateDTO) {
		
		if (updateDTO.getCustomerId() == null) {
			throw new IdNotFoundException("Id must be there to update any record...");
		}
		if(updateDTO.getContact() != null && customerDao.existsByContactAndIdNot(updateDTO.getContact(), updateDTO.getCustomerId())) {
			throw new DuplicateContactException("Contact already exists");
		}
		Optional<Customer> opt = customerDao.getCustomerById(updateDTO.getCustomerId());
		ResponseStructure<CustomerResponseDTO> response = new ResponseStructure<CustomerResponseDTO>();
		CustomerResponseDTO responseDTO = new CustomerResponseDTO();
		

		if (opt.isPresent()) {

			Customer customer = opt.get();
			
			customer.setCustomerName(updateDTO.getCustomerName());

			customer.setEmail(updateDTO.getEmail());

			customer.setContact(updateDTO.getContact());

			customer.setAddress(updateDTO.getAddress());

			customerDao.updateCustomer(customer);

			responseDTO.setCustomerId(opt.get().getCustomerId());
			responseDTO.setCustomerName(opt.get().getCustomerName());
			responseDTO.setEmail(opt.get().getEmail());
			responseDTO.setAddress(opt.get().getAddress());
			responseDTO.setContact(opt.get().getContact());

			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Record with id " + responseDTO.getCustomerId() + " is Updated successfully...");
			response.setData(responseDTO);

			return new ResponseEntity<ResponseStructure<CustomerResponseDTO>>(response, HttpStatus.OK);
		} else {
			throw new IdNotFoundException("No record with id " +  responseDTO.getCustomerId() + " is present in db...");
		}

	}

	// deleteCustomer
	public ResponseEntity<ResponseStructure<CustomerResponseDTO>> deleteCustomer(Integer id) {

		Optional<Customer> opt = customerDao.getCustomerById(id);

		if (opt.isPresent()) {
			ResponseStructure<CustomerResponseDTO> responseStructure = new ResponseStructure<CustomerResponseDTO>();
			CustomerResponseDTO responseDTO = new CustomerResponseDTO();
			responseDTO.setCustomerId(opt.get().getCustomerId());
			responseDTO.setCustomerName(opt.get().getCustomerName());
			responseDTO.setEmail(opt.get().getEmail());
			responseDTO.setAddress(opt.get().getAddress());
			responseDTO.setContact(opt.get().getContact());

			responseStructure.setStatusCode(HttpStatus.OK.value());
			responseStructure.setMessage("Record deleted with id " + id);
			responseStructure.setData(responseDTO);

			customerDao.deleteCustomer(id);

			return new ResponseEntity<ResponseStructure<CustomerResponseDTO>>(responseStructure, HttpStatus.OK);
		} else {
			throw new IdNotFoundException("Id does not exists");
		}

	}

//	getCustomerByContact
	public ResponseEntity<ResponseStructure<CustomerResponseDTO>> getCustomerByContact(Long contact) {

		Customer customer = customerDao.getCustomerByContact(contact);
		
		CustomerResponseDTO responseDTO = new CustomerResponseDTO();
		responseDTO.setCustomerId(customer.getCustomerId());
		responseDTO.setCustomerName(customer.getCustomerName());
		responseDTO.setContact(customer.getContact());
		responseDTO.setAddress(customer.getAddress());
		responseDTO.setEmail(customer.getEmail());
		
		ResponseStructure<CustomerResponseDTO> response = new ResponseStructure<CustomerResponseDTO>();
		response.setStatusCode(HttpStatus.FOUND.value());
		response.setMessage("Found Customer with Phone no. "+contact);
		response.setData(responseDTO);
		
		return new ResponseEntity<ResponseStructure<CustomerResponseDTO>>(response,HttpStatus.FOUND);
		
	}

}
