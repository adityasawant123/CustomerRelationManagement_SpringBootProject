package com.SpringBootProject.CustomerRelationshipManagement.dao;


import java.util.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import com.SpringBootProject.CustomerRelationshipManagement.entity.Customer;

@Repository
public class CustomerDao {

	//database code
	//@Autowired      //we can also use Autowired at place of constructor
     SessionFactory sf;

	public CustomerDao(SessionFactory sf) {
		super();
		this.sf = sf;
	}
     
     public String insertCustomer(Customer customer)
     {
    	Session session= sf.openSession();
    	Transaction tr=session.beginTransaction();
    	 //insert ,update , delete ->you need to use Transaction
    	//then use save method to save transaction ->session
        session.persist(customer);
    	tr.commit();
    	session.close();
    	
    	 return "Customer insert Successfully";
     }
     
     
     public List<Customer> getCustomersList()
     {
    	 Session session=sf.openSession();
    	 return session.createQuery("from Customer").list(); 
     }
     
     public Customer getCustomerById(int id)
     {
    	 //get -> It will return null if object not found in DB
    	 //put ->It will return ObjectNotFoundException if object not found in DB
    	 
    	 Session session=sf.openSession();
    	 return session.get(Customer.class, id);
     }
     
     public String updateCustomer(Customer customer)
     {
    	 Session session=sf.openSession();
    	 Transaction tr=session.beginTransaction();;
    	 //session.update(customer);
    	 //After hibernate 6 changes update() method is changed to merge() method
    	 session.merge(customer);
    	 tr.commit();
    	 session.close();
    	 return "Customer Updated Successfully";
     }
     
     public String deleteCustomerById(int id)
     {
    	 Session session=sf.openSession();
    	 Transaction tr=session.beginTransaction();
    	 Customer customer=session.get(Customer.class, id);
    	 //session.delete(customer);
    	 //After hibernate 6 changes delete() method is changed to remove() method
    	 session.remove(customer);
    	 tr.commit();
    	 session.close();
    	 return "Customer Deleted Successfully";
     }
     
     
     
     public String insertMultipleCustomers(List<Customer> customers)
     {
    	Session session= sf.openSession();
        Transaction tr=session.beginTransaction();
        for(Customer customer:customers)
        {
        	session.persist(customer);
        }
        tr.commit();
        session.close();
    	 
    	 return "Customers added successfully";
     }
     
     public List<Customer> getCustomersByFirstName(String firstName)
     {
    	 Session session=sf.openSession();
    	Query<Customer> customers= session.createQuery("from Customer c where c.firstName=:firstName",Customer.class);
    	customers.setParameter("firstName", firstName);
    	List<Customer> list= customers.list();
    	return list;
    	 
     }
     
     
     public List<Customer> getCustomersLessThanAge(int age)
     {
    	Session session= sf.openSession();
    	Query<Customer> customers= session.createQuery("from Customer c where c.age >:age",Customer.class);
    	customers.setParameter("age", age);
    	List<Customer> list=customers.list();
    	return list;

     }
}
