package com.SpringBootProject.CustomerRelationshipManagement.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.SpringBootProject.CustomerRelationshipManagement.dao.CustomerDao;
import com.SpringBootProject.CustomerRelationshipManagement.entity.Customer;
import com.SpringBootProject.CustomerRelationshipManagement.service.CustomerService;

@Service
public class CustomerServiceImpl implements CustomerService {

	CustomerDao customerDao;
	public CustomerServiceImpl(CustomerDao customer) {
		super();
		this.customerDao = customer;
	}




	@Override
	public String insertCustomer(Customer customer) {
		// TODO Auto-generated method stub
		String msg=customerDao.insertCustomer(customer);
		return msg;
	}




	@Override
	public List<Customer> getCustomersList() {
		return customerDao.getCustomersList();
	}




	@Override
	public Customer getCustomerById(int id) {
		
		return customerDao.getCustomerById(id);
	}




	@Override
	public String updateCustomer(Customer customer) {
		
		return customerDao.updateCustomer(customer);
	}




	@Override
	public String deleteCustomerById(int id) {
		// TODO Auto-generated method stub
		return customerDao.deleteCustomerById(id);
	}




	@Override
	public String insertMultipleCustomers(List<Customer> customers) {
		
		return customerDao.insertMultipleCustomers(customers);
	}




	@Override
	public List<Customer> getCustomersByFirstName(String firstName) {
		
		return customerDao.getCustomersByFirstName(firstName);
	}




	@Override
	public List<Customer> getCustomersLessThanAge(int age) {
		
		return customerDao.getCustomersLessThanAge(age);
	};

}
