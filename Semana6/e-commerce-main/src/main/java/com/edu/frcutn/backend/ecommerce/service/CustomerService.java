package com.edu.frcutn.backend.ecommerce.service;

import java.util.List;

import com.edu.frcutn.backend.ecommerce.model.Customer;
import com.edu.frcutn.backend.ecommerce.repository.CustomerRepository;

import jakarta.persistence.EntityManager;

public class CustomerService {
    
    public static Customer findById(String customerId, EntityManager em) {
        CustomerRepository repository = new CustomerRepository(em);

        return repository.findById(customerId);
    }

    public static List<Customer> findAll(EntityManager em) {
        CustomerRepository repository = new CustomerRepository(em);

        return repository.findAll();
    }

    public static void save(Customer customer, EntityManager em) {
        CustomerRepository repository = new CustomerRepository(em);
        if (CustomerService.findById(customer.getId(), em) == null) {
            repository.save(customer);
        }
    }
}
