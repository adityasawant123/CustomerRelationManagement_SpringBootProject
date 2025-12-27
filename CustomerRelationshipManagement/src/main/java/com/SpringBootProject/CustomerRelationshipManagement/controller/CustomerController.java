package com.SpringBootProject.CustomerRelationshipManagement.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SpringBootProject.CustomerRelationshipManagement.entity.Customer;
import com.SpringBootProject.CustomerRelationshipManagement.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
	
	CustomerService customerService;
	
	public CustomerController(CustomerService customerService)
	{
		super();
		this.customerService=customerService;
	}
	
	@PostMapping("/insert")
	public String insertCustomer(@RequestBody Customer customer)
	{
		String msg=customerService.insertCustomer(customer);
		return msg;
	}
	
	
	@GetMapping
	public List<Customer> getCustomersList()
	{
		return customerService.getCustomersList();
	}

	@GetMapping("/{id}")
	public Customer getCustomerById(@PathVariable int id)
	{
		return customerService.getCustomerById(id);
	}
	
	@PutMapping
    public String updateCustomer(@RequestBody Customer customer)
    {
    	return customerService.updateCustomer(customer);
    }
	
	@DeleteMapping("/{id}")
	public String deleteCustomerById(@PathVariable int id)
	{
		return customerService.deleteCustomerById(id);
	}
	
	
	@PostMapping
	public String insertMultipleCustomers(@RequestBody List<Customer> customers)
	{
		return customerService.insertMultipleCustomers(customers);
	}
	
	@GetMapping("/byName/{firstName}")
	public List<Customer> getCustomersByFirstName(@PathVariable String firstName)
	{
		return customerService.getCustomersByFirstName(firstName);
	}
	
	@GetMapping("/byage/{age}")
	public List<Customer> getCustomersLessThanAge(@PathVariable int age)
	{
		return customerService.getCustomersLessThanAge(age);
	}
}


