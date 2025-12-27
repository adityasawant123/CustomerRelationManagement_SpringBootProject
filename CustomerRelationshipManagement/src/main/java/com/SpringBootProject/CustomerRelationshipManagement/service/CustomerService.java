package com.SpringBootProject.CustomerRelationshipManagement.service;

import java.util.List;

import com.SpringBootProject.CustomerRelationshipManagement.entity.Customer;

public interface CustomerService {
	
	String insertCustomer(Customer customer);
	List<Customer> getCustomersList();
	
	Customer getCustomerById(int id);
	
	String updateCustomer(Customer customer);
	
	String deleteCustomerById(int id);
	
	String insertMultipleCustomers(List<Customer> customers);
	
	List<Customer> getCustomersByFirstName(String firstName);
	
	List<Customer> getCustomersLessThanAge(int age);
}
